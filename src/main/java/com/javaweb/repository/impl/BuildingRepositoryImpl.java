package com.javaweb.repository.impl;

import java.lang.reflect.Field;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.Collator;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.ResponseBody;

import com.javaweb.builder.BuildingSearchBuilder;
import com.javaweb.repository.BuildingRepository;
import com.javaweb.repository.entity.BuildingEntity;
import com.utils.NumberUtils;
import com.utils.StringUtil;

@Repository
public class BuildingRepositoryImpl implements BuildingRepository {
	static final String DB_URL = "jdbc:mysql://localhost:3306/estatebasic";
	static final String USER = "root";
	static final String PASS = "lam123";

	public static void joinTable(BuildingSearchBuilder buildingSearchBuilder , StringBuilder sql) {
		Long staffId = buildingSearchBuilder.getStaffId();
		if (staffId != null ) {
			sql.append(" INNER JOIN assignmentbuilding ab ON b.id = ab.buildingid ");
		}
		List<String> typeCode = buildingSearchBuilder.getTypeCode();
		if (typeCode != null && typeCode.size() > 0) {
			sql.append(" INNER JOIN buildingrenttype br ON b.id = br.buildingid  ");
			sql.append(" INNER JOIN renttype rt ON rt.id = br.renttypeid ");
		}
		Long rentAreaTo = buildingSearchBuilder.getAreaTo();
		Long rentAreaFrom = buildingSearchBuilder.getAreaFrom();
		if (rentAreaFrom != null|| rentAreaTo != null) {
			sql.append(" INNER JOIN rentarea ra ON ra.buildingid = b.id ");

		}
	}

public static void queryNomal(BuildingSearchBuilder buildingSearchBuilder, StringBuilder where) {
    try {
        Field[] fields = BuildingSearchBuilder.class.getDeclaredFields();
        for (Field item : fields) {
            item.setAccessible(true);  // cap quyen truy cap
            String fieldName = item.getName();

            if (!fieldName.equals("staffId") 
                    && !fieldName.equals("typeCode") 
                    && !fieldName.startsWith("area")
                    && !fieldName.startsWith("rentPrice")) {

                Object value = item.get(buildingSearchBuilder);
                if (value != null) {
                    if (item.getType().getName().equals("java.lang.Long") || item.getType().getName().equals("java.lang.Integer") ) {
                        where.append(" AND b." + fieldName + " = " + value);
                    } else if (item.getType().getName().equals("java.lang.String")){
                        where.append(" AND b." + fieldName + " LIKE '%" + value + "%' ");
                    }
                }
            }
        }
    } catch (Exception ex) {
        ex.printStackTrace();
    }
}


	public static void querySpecial(BuildingSearchBuilder buildingSearchBuilder, StringBuilder where) {
		Long staffId = buildingSearchBuilder.getStaffId();
		if (staffId != null ) {
			where.append(" AND ab.staffid = " + staffId);
		}
		Long rentAreaTo = buildingSearchBuilder.getAreaTo();
		Long rentAreaFrom = buildingSearchBuilder.getAreaFrom();
		if (rentAreaFrom != null) {
			where.append(" AND ra.value >=" + rentAreaFrom);
		}
		if (rentAreaTo != null) {
			where.append(" AND ra.value <=" + rentAreaTo);
		}
		Long rentPriceTo = buildingSearchBuilder.getRentPriceTo();
		Long rentPriceFrom = buildingSearchBuilder.getRentPriceFrom();

		if (rentPriceFrom != null) {
			where.append(" AND b.rentprice >= ").append(rentPriceFrom);
		}
		if (rentPriceTo != null) {
			where.append(" AND b.rentprice <= ").append(rentPriceTo);
		}
		// java 7 khi dung cho typeCode
		// if (typeCode != null && !typeCode.isEmpty()) {
		// 	List<String> code = new ArrayList<>();
		// 	for (String item : typeCode) {
		// 		code.add("'" + item + "'"); // thêm nháy đơn đúng chuẩn SQL
		// 	}
		// 	where.append(" AND rt.code IN (" + String.join(",", code) + ") ");
		// }
		// dungf Stream ( tu java 8 ) 
		List<String> typeCode = buildingSearchBuilder.getTypeCode();
		if (typeCode != null && !typeCode.isEmpty()) {
			where.append(" AND ( ");
			String sql = typeCode.stream()
					.map(it -> "rt.code LIKE '%" + it + "%'")
					.collect(Collectors.joining(" OR "));
			where.append(sql);
			where.append(") ");
		}
	}

	@Override
	public List<BuildingEntity> findAll(BuildingSearchBuilder buildingSearchBuilder) {
		StringBuilder sql = new StringBuilder(
				"SELECT  b.id, b.name, b.districtid, b.street, b.ward, b.floorarea, b.rentprice, b.managername, b.managerphonenumber, b.servicefee, b.brokeragefee, b.createddate FROM building b ");
		joinTable( buildingSearchBuilder, sql);
		StringBuilder where = new StringBuilder(" WHERE 1=1 ");
		StringBuilder groupBy = new StringBuilder(
				" GROUP BY b.id, b.name, b.districtid, b.street, b.ward, b.floorarea, b.rentprice, b.managername, b.managerphonenumber, b.servicefee, b.brokeragefee, b.createddate ");
		queryNomal( buildingSearchBuilder, where);
		querySpecial(buildingSearchBuilder, where);
		sql.append(where);
		sql.append(groupBy);
		List<BuildingEntity> result = new ArrayList<>();

		try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
				Statement stmt = conn.createStatement();
				ResultSet rs = stmt.executeQuery(sql.toString())) {
			while (rs.next()) {
				BuildingEntity buildingEntity = new BuildingEntity();
				buildingEntity.setId(rs.getLong("id")); 
				buildingEntity.setName(rs.getString("name"));
				buildingEntity.setWard(rs.getString("ward"));
				buildingEntity.setDistrictid(rs.getLong("districtid"));
				buildingEntity.setStreet(rs.getString("street"));
				buildingEntity.setFloorArea(rs.getLong("floorarea"));
				buildingEntity.setRentPrice(rs.getLong("rentprice"));
				buildingEntity.setServiceFee(rs.getString("servicefee"));
				buildingEntity.setBrokerageFee(rs.getLong("brokeragefee"));
				buildingEntity.setManagerName(rs.getString("managername"));
				buildingEntity.setManagerPhoneNumber(rs.getString("managerphonenumber"));
				result.add(buildingEntity);
			}

		} catch (SQLException e) {
			e.printStackTrace();
			System.out.println("Connected database failed...");
		}
		return result;
	}

}

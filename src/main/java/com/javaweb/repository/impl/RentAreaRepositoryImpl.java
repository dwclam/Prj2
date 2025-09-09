package com.javaweb.repository.impl;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.javaweb.repository.RentAreaRepository;
import com.javaweb.repository.entity.RentAreaEntity;
import com.utils.ConnectionJDBCutil;
@Repository
public class RentAreaRepositoryImpl implements RentAreaRepository {
    // static final String DB_URL = "jdbc:mysql://localhost:3306/estatebasic";
	// static final String USER = "root";
	// static final String PASS = "lam123";   // Khong can vi co o ConnectionJDBCutil
    @Override
    public List<RentAreaEntity> getValueByBuildingId(Long id) {
        String sql = " SELECT * FROM rentarea ra WHERE ra.buildingid = " + id + ";";
        List<RentAreaEntity> rentAreas = new ArrayList<>();
         try (Connection conn = ConnectionJDBCutil.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                RentAreaEntity areaEntity = new RentAreaEntity();
                areaEntity.setValue(rs.getString("value"));
                rentAreas.add(areaEntity);

            }

        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Connected database failed...");
        }
        return rentAreas;
    }
    
}

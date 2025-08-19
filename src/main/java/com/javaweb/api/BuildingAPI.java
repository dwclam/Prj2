package com.javaweb.api;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.javaweb.model.BuildingDTO;
import com.javaweb.model.ErrorResponseDTO;
import com.javaweb.service.BuildingService;

import customexception.FieldRequiredException;

@RestController
public class BuildingAPI {
//    	@RequestMapping(value="/api/building/", method = RequestMethod.GET)
//    	public void getBuilding(@RequestParam(value = "name", required = false) String nameBuilding , 
//    			             @RequestParam(value = "numberOfBasement", required = false) Integer number,
//    			             @RequestParam(value = "ward", required = false) String ward) {
//    		// xử lí dưới database xong rồi
//    		System.out.println(nameBuilding + " " + number + " " + ward  );
//    		
//    }
    //	@RequestMapping(value="/api/building/", method = RequestMethod.GET)
   // 	@ResponseBody
//	@GetMapping(value = "/api/building/")
//    	public Object getBuilding(@RequestParam(value = "name", required = false) String nameBuilding , 
//    			             @RequestParam(value = "numberOfBasement", required = false) Integer number,
//    			             @RequestParam(value = "ward", required = false) String ward,
//    			             @RequestParam(value = "street", required = false) String street) {
//    		// xử lí dưới database xong rồi
//		try {
//			System.out.println(5/0);
//		}
//		catch(Exception e) {
//			ErrorResponseDTO errorResponseDTO = new ErrorResponseDTO();
//			errorResponseDTO.setError(e.getMessage());
//			List<String> details =new ArrayList<>();
//			details.add("so nguyen kh chia ddc cho 0 ");
//			errorResponseDTO.setDetail(details);
//			return errorResponseDTO;
//			
//		}
//    		BuildingDTO result = new BuildingDTO();
//    		result.setName(nameBuilding);
//    		result.setNumberOfBasement(number);
//    		result.setStreet(street);
//    		result.setWard(ward);
//    	
//    		return result ;
//    		
//    		
//    }
	@Autowired
	private BuildingService buildingService ;
	@GetMapping(value = "/api/building/")
	public List<BuildingDTO> getBuilding(@RequestParam(name  = "name" , required = false) String name ,
			 							 @RequestParam(name = "districtid" , required = false) Long district,
			 							 @RequestParam(name = "typeCode" , required = false) List<String> typeCode)  {
		
		List<BuildingDTO> result = buildingService.findAll(name, district);
		
		return result;		
}
	public void valiDate(BuildingDTO buildingDTO) throws FieldRequiredException {
	  if ( buildingDTO.getName() == null || buildingDTO.getName().equals("") || buildingDTO.getNumberOfBasement()==null) {
		  throw new FieldRequiredException(" name or numberofbasement is null ");
	  }
	}
//	@GetMapping(value = "/api/building/")
//	public List<BuildingDTO> getBuilding(@RequestParam(value = "name", required = false) String nameBuilding , 
//			             @RequestParam(value = "numberOfBasement", required = false) Integer number,
//			             @RequestParam(value = "ward", required = false) String ward,
//			             @RequestParam(value = "street", required = false) String street) {
//		// xử lí dưới database xong rồi
//		BuildingDTO result = new BuildingDTO();
//		result.setName(nameBuilding);
//		result.setNumberOfBasement(number);
//		result.setStreet(street);
//		result.setWard(ward);
//		
//		List<BuildingDTO> listBuilding = new ArrayList<>();
//		
//		BuildingDTO buildingDTO1 = new BuildingDTO();
//		buildingDTO1.setName("AAA Building");
//		buildingDTO1.setNumberOfBasement(3);
//		buildingDTO1.setStreet("Giai Phong");
//		buildingDTO1.setWard("Tan Mai");
//		
//		BuildingDTO buildingDTO2 = new BuildingDTO();
//		buildingDTO2.setName("ABC Tower");
//		buildingDTO2.setNumberOfBasement(2);
//		buildingDTO2.setStreet("Minh Khai");
//		buildingDTO2.setWard("Dinh Cong");
//		
//		listBuilding.add(buildingDTO1);
//		listBuilding.add(buildingDTO2);
//		listBuilding.add(result);
//		
//	
//		return listBuilding;
//		
//		
//}
//    	@RequestMapping(value="/api/building/", method = RequestMethod.POST)
//    	public void getBuilding2(@RequestBody Map<String,String> params ){
//    		System.out.println("ok" );
//    		
//    }
//    	@RequestMapping(value="/api/building/", method = RequestMethod.POST)
//    	public void getBuilding3(@RequestBody BuildingDTO bdDTO){
//    		System.out.println("ok" );
//    		
//    }
	
    	@DeleteMapping(value="/api/building/{id}/{name}/")
    	public void deleteBuilding(@PathVariable Integer id ,
    			                   @PathVariable String name ,
    			                   @RequestParam(value = "ward", required = false) String ward) {
    		// System.out.println(5/0);
    		System.out.print("Da xoa toa nha " + id + " roi nhe >.<");
    	}
}














package com.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Entity.Employee;
import com.Service.EmployeeService;

@RestController
@CrossOrigin
public class EmployeeController {
	
	@Autowired
	EmployeeService eserv;
	
//	@PostMapping("/addemployee")
//	public String addEmp(@RequestBody Employee e) {
//		return eserv.addEmp(e);
//	}
//	
	
	@PostMapping("/addemployee")
	public String addEmp(@RequestBody Employee e) {
		return eserv.addEmp(e);
	}
	
	@GetMapping("/findallemployees")
	public List<Employee> findAllEmployees(){
		return eserv.findAllEmployees();
		
	}
	
	// find by id
		@GetMapping("/findempbyid")
		public List<Employee> getEmpById(@RequestParam int empid) {
		    return eserv.findempbyid(empid);
		}
		
		
		// delete by id
//		@DeleteMapping("/deleteempbyid")
//		public String deleteempbyid(@RequestParam int empid) {
//			return eserv.deleteempbyid(empid);
//		}

		@DeleteMapping("/deleteempbyid")
		public String deleteempbyid(@RequestParam int empid) {
			return eserv.deleteempbyid(empid);
		}
		
		// update
		@PutMapping("/updateemp")
		public String updateemp(@RequestParam int empid, @RequestBody Employee newemp) {
			return eserv.updateemp(empid, newemp);
		}

		@GetMapping("/findByFirstname")
		public List<Employee> findByFirstname(@RequestParam String firstname) {
			return eserv.findByFirstname(firstname);
		}

		@GetMapping("/findByLastname")
		public List<Employee> findByLastname(@RequestParam String lastname) {
			return eserv.findByLastname(lastname);
		}

		@GetMapping("/findByDepartment")
		public List<Employee> findByDepartment(@RequestParam String department) {
			return eserv.findByDepartment(department);
		}

		@GetMapping("/findByDesignation")
		public List<Employee> findByDesignation(@RequestParam String designation) {
			return eserv.findByDesignation(designation);
		}
	
	

}

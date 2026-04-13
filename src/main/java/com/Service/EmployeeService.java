package com.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Entity.ContactMessage;
import com.Entity.Employee;
import com.Repository.EmployeeRepository;

@Service
public class EmployeeService {
	
	@Autowired
	EmployeeRepository eresp;
	
	//add record
//	public String addEmp(Employee e) {
//		eresp.save(e);
//		return "Employee record added successfully";
//	}
	
//	public String addEmp(Employee e) {
//		eresp.save(e);
//		return "Employee record added successfully";
//	}
	
	public String  addEmp(Employee e) {
		eresp.save(e);
		return "Employee record added successfully";
	}
	
	public List<Employee> findAllEmployees(){
		return eresp.findAll();
	}
	
	
	
	public List<Employee> findempbyid(int empid){
		return eresp.findById(empid)
				.map(List::of)
				.orElse(List.of());
	}
		
		
	
	
	
	public String deleteempbyid(int empid) {
		Employee existemp=eresp.findById(empid).orElse(null);
		if(existemp==null) {
			return "No record found for given empid";
		}
		else {
			eresp.deleteById(empid);
			return "Employee Record delete successfully!!!";
		}
	}
	
	

		// update

	public String updateemp(int empid, Employee newemp) {
		
		Employee existemp=eresp.findById(empid).orElseGet(null);
		if(existemp==null) {
			return "No record found for given empid";
		}
			if (newemp.getFirstname() == null && newemp.getMiddlename() == null && newemp.getLastname() == null
					&& newemp.getEmail() == null && newemp.getContactno() == 0.0 && newemp.getGender() == null
					&& newemp.getDob() == null && newemp.getCaddress() == null && newemp.getPaddress() == null
					&& newemp.getPanno() == null && newemp.getEdu() == null && newemp.getProfile() == null
					&& newemp.getAdharno() == 0 && newemp.getStatus() == null && newemp.getExp() == 0
					&& newemp.getSalary() == 0.0 && newemp.getDesignation() == null && newemp.getDepartment() == null
					&& newemp.getReportingmanager() == null && newemp.getWorklocation() == null
					&& newemp.getJoiningdate() == null) {
				return "NO data provided for update operation";
			}
			if (newemp.getFirstname() != null) {
				existemp.setFirstname(newemp.getFirstname());
			}
			if (newemp.getMiddlename() != null) {
				existemp.setMiddlename(newemp.getMiddlename());
			}
			if (newemp.getLastname() != null) {
				existemp.setLastname(newemp.getLastname());
			}
			if (newemp.getEmail() != null) {
				existemp.setEmail(newemp.getEmail());
			}
			if (newemp.getContactno() != 0.0) {
				existemp.setContactno(newemp.getContactno());
			}
			if (newemp.getGender() != null) {
				existemp.setGender(newemp.getGender());
			}
			if (newemp.getDob() != null) {
				existemp.setDob(newemp.getDob());
			}
			if (newemp.getCaddress() != null) {
				existemp.setCaddress(newemp.getCaddress());
			}
			if (newemp.getPaddress() != null) {
				existemp.setPaddress(newemp.getPaddress());
			}
			if (newemp.getPanno() != null) {
				existemp.setPanno(newemp.getPanno());
			}
			if (newemp.getEdu() != null) {
				existemp.setEdu(newemp.getEdu());
			}
			if (newemp.getProfile() != null) {
				existemp.setProfile(newemp.getProfile());
			}
			if (newemp.getAdharno() != 0) {
				existemp.setAdharno(newemp.getAdharno());
			}
			if (newemp.getStatus() != null) {
				existemp.setStatus(newemp.getStatus());
			}
			if (newemp.getExp() != 0) {
				existemp.setExp(newemp.getExp());
			}
			if (newemp.getSalary() != 0.0) {
				existemp.setSalary(newemp.getSalary());
			}
			if (newemp.getDesignation() != null) {
				existemp.setDesignation(newemp.getDesignation());
			}
			if (newemp.getDepartment() != null) {
				existemp.setDepartment(newemp.getDepartment());
			}
			if (newemp.getReportingmanager() != null) {
				existemp.setReportingmanager(newemp.getReportingmanager());
			}
			if (newemp.getWorklocation() != null) {
				existemp.setWorklocation(newemp.getWorklocation());
			}
			if (newemp.getJoiningdate() != null) {
				existemp.setJoiningdate(newemp.getJoiningdate());
			}
			eresp.save(existemp);
			return "Employee Record Update Sucessfully!!";
		}
		
		//derived methods

		public List<Employee> findByFirstname(String firstname) {
			return eresp.findByFirstname(firstname);
		}

		public List<Employee> findByLastname(String lastname) {
			return eresp.findByLastname(lastname);
		}

		public List<Employee> findByDepartment(String department) {
			return eresp.findByDepartment(department);
		}

		public List<Employee> findByDesignation(String designation) {
			return eresp.findByDesignation(designation);
		}
		
		
		
		//ContactMEssage
		
		
}

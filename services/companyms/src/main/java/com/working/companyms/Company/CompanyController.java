package com.working.companyms.Company;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.working.companyms.service.CompanyService;

@RestController
@RequestMapping(value= "/company")
public class CompanyController {
	@Autowired
	private CompanyService companyService;
	
	
	@GetMapping("/getAllCompany")
	public ResponseEntity<List<Company>> getAllCompany(){
		return ResponseEntity.ok(companyService.getAllCompany());
		
	}
	
	@PostMapping("/createCompany")
	public ResponseEntity<String> addCompany(@RequestBody Company company){
		companyService.createCompany(company);
		return new ResponseEntity<String>("Company created succefully", HttpStatus.CREATED);
		
		
	}
	
	@DeleteMapping("/deleteCompany/{id}")
	public ResponseEntity<String> deleteCompany(@PathVariable long id){
		if(companyService.removeCompany(id)) {
			return new ResponseEntity<String>("Delete company successfully", HttpStatus.OK);
		}
		return new ResponseEntity<String>("company not found", HttpStatus.NOT_FOUND);
	}
	
	@GetMapping("/getCompanyById/{id}")
	public ResponseEntity<Company> getCompanyById(@PathVariable long id){
		if(companyService.getCompany(id) !=null) {
			return new ResponseEntity<Company>(companyService.getCompany(id),HttpStatus.OK);
		}
		return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	}
	
	@PutMapping("/updateCompany/{id}")
	public ResponseEntity<String> updateCompany(@PathVariable long id, @RequestBody Company company){
		if(companyService.updateCompany(id, company)) {
			return new ResponseEntity<String>("comapny updated successfully", HttpStatus.OK);
		}
		return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	}
	



}

package com.working.companyms.service;

import java.util.List;

import com.working.companyms.Company.Company;
import com.working.companyms.DTO.ReviewMessageDTO;

public interface CompanyService {
	
	public List <Company> getAllCompany();
	public void createCompany(Company company);
	public Company getCompany(long id);
	public boolean removeCompany(long id);
	public boolean updateCompany(long id,Company company);
	public void updateCompanyRating(ReviewMessageDTO reviewMessageDTO);
	

}

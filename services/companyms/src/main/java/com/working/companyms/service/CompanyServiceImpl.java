package com.working.companyms.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.working.companyms.Company.Company;
import com.working.companyms.DTO.ReviewMessageDTO;
import com.working.companyms.clients.ReviewClient;

@Service
public class CompanyServiceImpl implements CompanyService {

	@Autowired
	CompanyRepository companyRepository;
	
	@Autowired
	ReviewClient reviewClient;
	

	@Override
	public List<Company> getAllCompany() {
		return companyRepository.findAll();
	}

	@Override
	public void createCompany(Company company) {
		companyRepository.save(company);

	}

	@Override
	public Company getCompany(long id) {
		try {
			Optional<Company> optionalCompany = companyRepository.findById(id);
			return optionalCompany.get();
		} catch (Exception e) {
			return null;
		}
		
	}

	@Override
	public boolean removeCompany(long id) {
		try {
			companyRepository.deleteById(id);
			return true;
			
		}catch (Exception e) {
			return false;
		}
		
	}

	@Override
	public boolean updateCompany(long id, Company company) {
		
		try {
			Optional<Company> optionalCompany = companyRepository.findById(id);
			Company newCompany = optionalCompany.get();
			newCompany.setCity(company.getCity());
			newCompany.setCompanyName(company.getCompanyName());
			newCompany.setTotalEmployee(company.getTotalEmployee());
			companyRepository.save(newCompany);
			return true;
		} catch (Exception e) {
			return false;
		}
		
	}

	@Override
	public void updateCompanyRating(ReviewMessageDTO reviewMessageDTO) {
		Company company = getCompany(reviewMessageDTO.getCompanyId());
		double averageRating  = reviewClient.getAverageRating(reviewMessageDTO.getCompanyId());
		System.out.println("averageRating = "+averageRating);
		company.setRating(averageRating);
		companyRepository.save(company);
		
	}

}

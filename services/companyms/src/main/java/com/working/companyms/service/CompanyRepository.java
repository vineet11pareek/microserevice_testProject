package com.working.companyms.service;

import org.springframework.data.jpa.repository.JpaRepository;

import com.working.companyms.Company.Company;

public interface CompanyRepository extends JpaRepository<Company,Long> {

}

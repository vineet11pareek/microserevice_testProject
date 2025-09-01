package com.working.jobms.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.working.jobms.external.Company;

@FeignClient(name = "COMPANY-MICROSERVICES",url = "${company-service.url}")
public interface CompanyClient {
	
	@GetMapping("/company/getCompanyById/{id}")
	Company getCompany(@PathVariable long id);

}

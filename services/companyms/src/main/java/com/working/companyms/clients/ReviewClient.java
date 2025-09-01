package com.working.companyms.clients;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@FeignClient(name = "REVIEW-MICROSERVICES",url = "${review-service.url}")
public interface ReviewClient {
	
	@GetMapping("/review/getAverageRating")
	public double getAverageRating(@RequestParam Long companyId );
	

}

package com.working.companyms.messaging;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.working.companyms.DTO.ReviewMessageDTO;
import com.working.companyms.service.CompanyService;

@Service
public class ReviewMessageConsumer {
	
	@Autowired
	private final CompanyService companyService;

	public ReviewMessageConsumer(CompanyService companyService) {
		super();
		this.companyService = companyService;
	}
	
	@RabbitListener(queues = "companyRatingQueue")
	public void consumeMessage(ReviewMessageDTO reviewMessageDTO) {
		companyService.updateCompanyRating(reviewMessageDTO);
		
	}

}

package com.working.reviewms.messaging;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.working.reviewms.DTO.ReviewMessageDTO;
import com.working.reviewms.Review.Review;

@Service
public class ReviewMessageProducer {

	@Autowired
	private final RabbitTemplate rabbitTemplate;
	

	public ReviewMessageProducer(RabbitTemplate rabbitTemplate) {
		super();
		this.rabbitTemplate = rabbitTemplate;
	}


	public void sendMessage(Review review) {
		ReviewMessageDTO reviewMessageDTO = new ReviewMessageDTO(review.getReviewId(), review.getName(),
				review.getDescription(), review.getReviewStar(), review.getCompanyId());
		rabbitTemplate.convertAndSend("companyRatingQueue", reviewMessageDTO);
	}

}

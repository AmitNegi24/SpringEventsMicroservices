package com.amit.email_service.kafka;

import com.amit.base_domains.dto.OrderEvent;
import com.amit.email_service.service.EmailService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class OrderConsumer {
    @Autowired
    private EmailService emailService;
    private static final Logger logger = LoggerFactory.getLogger(OrderConsumer.class);

    @KafkaListener(
            topics = "${spring.kafka.topic.name}",
            groupId = "${spring.kafka.consumer.group-id}")
    public void consume(OrderEvent orderEvent){
        logger.info("Order event received in email service =>" + orderEvent.toString());

        //send the email to customer
        try {
            emailService.sendEmail(orderEvent.getOrder());
        } catch (Exception e) {
            logger.error("Error processing order event", e);
        }

    }

}

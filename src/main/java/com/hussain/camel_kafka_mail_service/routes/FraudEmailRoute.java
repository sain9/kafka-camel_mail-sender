package com.hussain.camel_kafka_mail_service.routes;

import com.hussain.camel_kafka_mail_service.service.EmailService;
import org.apache.camel.builder.RouteBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class FraudEmailRoute extends RouteBuilder {

    @Autowired
    private EmailService emailService;

    @Override
    public void configure() throws Exception {
        from("kafka:fraud_topic?brokers=localhost:9092&groupId=fraud-email-group&autoOffsetReset=earliest")
                .routeId("fraud-to-email-route")
                .process(exchange -> {
                    String message = exchange.getIn().getBody(String.class);
                    System.out.println("\n=== KAFKA MESSAGE ===");
                    System.out.println(message);
                    System.out.println("=====================\n");
                    emailService.sendFraudAlert(message);
                    System.out.println("✅ Email sent to officialhussain14@gmail.com");
                });
    }
}
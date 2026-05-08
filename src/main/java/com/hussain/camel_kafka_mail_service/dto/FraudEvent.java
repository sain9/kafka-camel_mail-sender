package com.hussain.camel_kafka_mail_service.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FraudEvent {
    private String username;
    private String fraudReason;
    private String fraudTime;
}
package com.hussain.camel_kafka_mail_service.processor;

import com.hussain.camel_kafka_mail_service.dto.FraudEvent;
import org.apache.camel.Exchange;
import org.apache.camel.Processor;
import org.springframework.stereotype.Component;

@Component
public class EmailProcessor implements Processor {

    @Override
    public void process(Exchange exchange) throws Exception {
        FraudEvent fraudEvent = exchange.getIn().getBody(FraudEvent.class);

        // Create HTML email body
        String emailBody = buildHtmlEmail(fraudEvent);

        // Set email body
        exchange.getIn().setBody(emailBody);

        // Set content type to HTML
        exchange.getIn().setHeader("Content-Type", "text/html; charset=UTF-8");
    }

    private String buildHtmlEmail(FraudEvent fraudEvent) {
        return String.format("""
            <html>
            <head>
                <style>
                    body { font-family: Arial, sans-serif; }
                    .container { padding: 20px; background-color: #f8f9fa; }
                    .header { background-color: #dc3545; color: white; padding: 10px; }
                    .content { padding: 20px; background-color: white; margin-top: 10px; }
                    .alert { color: #dc3545; font-weight: bold; }
                    .info { margin: 10px 0; }
                    .label { font-weight: bold; color: #495057; }
                </style>
            </head>
            <body>
                <div class="container">
                    <div class="header">
                        <h2>⚠️ FRAUD ALERT DETECTED</h2>
                    </div>
                    <div class="content">
                        <p class="alert">A potential fraud activity has been detected!</p>
                        <div class="info">
                            <span class="label">Username:</span> %s
                        </div>
                        <div class="info">
                            <span class="label">Fraud Reason:</span> %s
                        </div>
                        <div class="info">
                            <span class="label">Time:</span> %s
                        </div>
                        <hr/>
                        <p>Please investigate this activity immediately.</p>
                        <small>This is an automated alert from Fraud Detection System.</small>
                    </div>
                </div>
            </body>
            </html>
            """,
            fraudEvent.getUsername(),
            fraudEvent.getFraudReason(),
            fraudEvent.getFraudTime()
        );
    }
}
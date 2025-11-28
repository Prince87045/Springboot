package com.example.prince.Module1;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Primary
@Component
public class EmailNotificationService implements NotificationService {
    @Override
    public void sendSms() {
        System.out.println("Sending Email notification");
    }
}

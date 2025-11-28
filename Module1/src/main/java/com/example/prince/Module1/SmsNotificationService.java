package com.example.prince.Module1;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Primary
public class SmsNotificationService implements NotificationService{
    @Override
    public void sendSms() {
        System.out.println("Sending Sms Notification");
    }
}

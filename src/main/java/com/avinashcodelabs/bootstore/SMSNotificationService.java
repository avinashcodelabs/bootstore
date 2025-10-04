package com.avinashcodelabs.bootstore;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service("sms")
public class SMSNotificationService implements NotificationService {

    @Value("${notification.sms.noontries:10}")
    private Integer noofTries;

    @Override
    public void send(String message) {
        System.out.println("SMS");
        System.out.println("noofTries: " + noofTries);
        System.out.println(message);
    }
}

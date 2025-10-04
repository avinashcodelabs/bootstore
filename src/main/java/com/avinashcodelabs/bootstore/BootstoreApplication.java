package com.avinashcodelabs.bootstore;

import com.avinashcodelabs.bootstore.entities.User;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BootstoreApplication {

    public static void main(String[] args) {
        var context = SpringApplication.run(BootstoreApplication.class, args);
        var notification = context.getBean(NotificationManager.class);
        notification.sendNotification("Credited 500$");

    }

}

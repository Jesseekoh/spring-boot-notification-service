package com.jesseekoh.notification_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class NotificationServiceApplication {

	public static void main(String[] args) {
		var context = SpringApplication.run(NotificationServiceApplication.class, args);

		var manager = context.getBean(NotificationManager.class);
		manager.sendNotification("Skibidi");
	}

}

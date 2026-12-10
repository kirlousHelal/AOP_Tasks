package org.example.Lab1.Services;

import org.example.Lab1.Interfaces.NotificationService;

public class NotificationServiceImpl implements NotificationService {


    @Override
    public void sendEmail(String to, String message) {
        IO.println("I am Sending Email To: " + to + " And The Message is: " + message);
    }

    @Override
    public void sendSms(String to, String message) {
        IO.println("I am Sending Sms To: " + to + " And The Message is: " + message);
    }
}

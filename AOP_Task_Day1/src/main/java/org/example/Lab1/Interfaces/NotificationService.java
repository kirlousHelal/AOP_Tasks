package org.example.Lab1.Interfaces;

public interface NotificationService {

    void sendEmail(String to, String message);

    void sendSms(String to,String message);
}

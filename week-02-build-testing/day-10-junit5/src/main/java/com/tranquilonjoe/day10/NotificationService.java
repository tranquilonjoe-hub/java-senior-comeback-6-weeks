package com.tranquilonjoe.day10;

public interface NotificationService {

    void sendEmail(String email, String message);

    void send(NotificationRequest request);

}

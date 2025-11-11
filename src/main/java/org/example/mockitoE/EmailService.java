package org.example.mockitoE;

public class EmailService {
    public boolean sendEmail(String to, String message) {
        System.out.println("Envoi d'email à " + to + ": " + message);
        return true;
    }
}
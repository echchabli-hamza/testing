package org.example.mockitoE;


import org.springframework.stereotype.Service;

@Service
public class EmailService {
    public boolean sendEmail(String to, String message) {
        System.out.println("Envoi d'email à " + to + ": " + message);
        return true;
    }
}
package org.example.mockitoE;

public class NotificationService {

    private final UserRepository userRepository;
    private final EmailService emailService;

    public NotificationService(UserRepository userRepository, EmailService emailService) {
        this.userRepository = userRepository;
        this.emailService = emailService;
    }

    public boolean notifyUser(Long userId, String message) {
        return userRepository.findById(userId)
                .map(user -> emailService.sendEmail(user.getName(), message))
                .orElse(false);
    }
}

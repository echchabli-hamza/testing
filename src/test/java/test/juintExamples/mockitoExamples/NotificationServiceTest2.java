package test.juintExamples.mockitoExamples;

import org.example.Main;
import org.example.mockitoE.User;
import org.example.mockitoE.UserRepository;
import org.example.mockitoE.EmailService;
import org.example.mockitoE.NotificationService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@SpringBootTest(classes = Main.class)
class NotificationServiceTest2 {

    @MockBean
    private UserRepository userRepository;

    @MockBean
    private EmailService emailService;

    @Autowired
    private NotificationService notificationService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testNotifyUserSuccess() {
        // Simulation
        User user = new User( "Hamza");
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(emailService.sendEmail("Hamza", "Hello")).thenReturn(true);


        boolean result = notificationService.notifyUser(1L, "Hello");

        assertTrue(result);

        // Vérification des interactions
        verify(userRepository).findById(1L);
        verify(emailService).sendEmail("Hamza", "Hello");
    }

    @Test
    void testNotifyUserFailUserNotFound() {
        when(userRepository.findById(2L)).thenReturn(Optional.empty());

        boolean result = notificationService.notifyUser(2L, "Hello");

        assertFalse(result);
        verify(userRepository).findById(2L);
        verifyNoInteractions(emailService);
    }

    @Test
    void testArgumentCaptor() {
        User user = new User( "Hamza");
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(emailService.sendEmail(anyString(), anyString())).thenReturn(true);

        notificationService.notifyUser(1L, "Bonjour");


        ArgumentCaptor<String> emailCaptor = ArgumentCaptor.forClass(String.class);
        ArgumentCaptor<String> messageCaptor = ArgumentCaptor.forClass(String.class);

        verify(emailService).sendEmail(emailCaptor.capture(), messageCaptor.capture());

        assertEquals("Hamza", emailCaptor.getValue());
        assertEquals("Bonjour", messageCaptor.getValue());
    }
}

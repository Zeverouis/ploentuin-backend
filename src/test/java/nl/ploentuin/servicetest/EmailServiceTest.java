package nl.ploentuin.servicetest;

import jakarta.mail.internet.MimeMessage;
import nl.ploentuin.ploentuin.service.EmailService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mail.MailSendException;
import org.springframework.mail.javamail.JavaMailSender;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmailServiceTest {

    @Mock
    private JavaMailSender javaMailSender;

    @Mock
    private MimeMessage mimeMessage;

    @InjectMocks
    private EmailService emailService;

    @Test
    void testConstructorAndCoverage() {
        EmailService service = new EmailService(javaMailSender);
        assertNotNull(service);
    }

    @Test
    void testSendPasswordResetEmailSuccess() {
        when(javaMailSender.createMimeMessage()).thenReturn(mimeMessage);

        assertDoesNotThrow(() ->
                emailService.sendPasswordResetEmail("user@example.com", "token123")
        );

        verify(javaMailSender, times(1)).send(mimeMessage);
    }

    @Test
    void testSendVerificationEmailSuccess() {
        when(javaMailSender.createMimeMessage()).thenReturn(mimeMessage);

        assertDoesNotThrow(() ->
                emailService.sendVerificationEmail("user@example.com", "token456")
        );

        verify(javaMailSender, times(1)).send(mimeMessage);
    }


    @Test
    void testSendPasswordResetEmailThrowsOnEnd() {

        when(javaMailSender.createMimeMessage()).thenReturn(mimeMessage);

        doThrow(new MailSendException("fail")).when(javaMailSender).send(mimeMessage);

        assertThrows(RuntimeException.class, () ->
                emailService.sendPasswordResetEmail("fail@example.com", "token123")
        );
    }

    @Test
    void testSendVerificationEmailThrowsOnEnd() {
        when(javaMailSender.createMimeMessage()).thenReturn(mimeMessage);

        doThrow(new MailSendException("fail")).when(javaMailSender).send(mimeMessage);

        assertThrows(RuntimeException.class, () ->
                        emailService.sendVerificationEmail("fail@example.com", "token456")

        );
    }

    @Test
    void testSendPasswordResetEmailThrowsOnStart() {
        when(javaMailSender.createMimeMessage()).thenAnswer(invocation -> {
            throw new jakarta.mail.MessagingException("Early failure");
        });

        assertThrows(RuntimeException.class, () ->
                emailService.sendPasswordResetEmail("fail@example.com", "token123")
        );
    }

    @Test
    void testSendVerificationEmailThrowsOnStart() {
        when(javaMailSender.createMimeMessage()).thenAnswer(invocation -> {
            throw new jakarta.mail.MessagingException("Early failure");
        });

        assertThrows(RuntimeException.class, () ->
                emailService.sendVerificationEmail("fail@example.com", "token456")
        );
    }
}


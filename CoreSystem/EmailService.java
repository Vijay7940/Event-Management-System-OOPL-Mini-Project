package CoreSystem;

import java.util.Properties;
import javax.mail.*;
import javax.mail.internet.*;
import javax.activation.*;

import java.io.File;

/**
 * EmailService - simple wrapper to send plain emails or emails with a file attachment.
 * Uses Gmail SMTP
 */
public class EmailService {

    // Replace with your sender details. Keep these private.
    private static final String SENDER_EMAIL = "vijaykpatil1818@gmail.com";
    // Use the exact 16-character app password (no extra spaces).
    private static final String APP_PASSWORD = "maivsxurziiljvcv";

    // 1. Simple text email
    public static void sendEmail(String to, String subject, String messageText) {
        try {
            Session session = getSession();

            Message msg = new MimeMessage(session);
            msg.setFrom(new InternetAddress(SENDER_EMAIL));
            msg.setRecipient(Message.RecipientType.TO, new InternetAddress(to));
            msg.setSubject(subject);
            msg.setText(messageText);

            Transport.send(msg);
            System.out.println("Email sent to " + to);

        } catch (Exception e) {
            System.out.println("Email sending failed: " + e.getMessage());
        }
    }

    // 2. Email with PDF attachment
    public static void sendEmailWithAttachment(String to, String subject, String messageText, String filePath) {
        try {
            Session session = getSession();

            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(SENDER_EMAIL));
            message.setRecipient(Message.RecipientType.TO, new InternetAddress(to));
            message.setSubject(subject);

            // Email body
            MimeBodyPart textPart = new MimeBodyPart();
            textPart.setText(messageText);

            // Attachment part
            MimeBodyPart attachmentPart = new MimeBodyPart();
            File file = new File(filePath);
            if (!file.exists()) {
                System.out.println("Attachment file not found: " + filePath);
            } else {
                attachmentPart.attachFile(file);
            }

            // Combine
            Multipart multipart = new MimeMultipart();
            multipart.addBodyPart(textPart);
            if (file.exists()) multipart.addBodyPart(attachmentPart);

            message.setContent(multipart);

            Transport.send(message);
            System.out.println("Email with PDF sent to " + to);

        } catch (Exception e) {
            System.out.println("Attachment email failed: " + e.getMessage());
        }
    }

    // Gmail SMTP session
    private static Session getSession() {
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        return Session.getInstance(props, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                // trim in case somebody accidentally pasted spaces
                return new PasswordAuthentication(SENDER_EMAIL, APP_PASSWORD == null ? "" : APP_PASSWORD.trim());
            }
        });
    }
}

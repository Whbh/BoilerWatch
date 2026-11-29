import jakarta.activation.DataHandler;
import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import jakarta.mail.internet.MimeBodyPart;
import jakarta.mail.internet.MimeMultipart;

import java.io.FileInputStream;
import java.util.Properties;
import java.io.File;
import java.io.IOException;


public class CrimeLogSender {
    public static void sendMostRecentCrimeLog(String file) {

        /*
        Used angus Mail to streamline sending an email with savedCrimeLog.txt for users.
         */

        Properties config = new Properties();
        try (FileInputStream getInfo = new FileInputStream("config.properties")) {
            config.load(getInfo);
        } catch (IOException ex) {
            throw new RuntimeException("Could not load config.properties", ex);
        }

        final String username = config.getProperty("sender.email");
        final String password = config.getProperty("sender.app.password");

        Properties prop = new Properties();
        prop.put("mail.smtp.host", "smtp.gmail.com");
        prop.put("mail.smtp.port", "465");
        prop.put("mail.smtp.auth", "true");
        prop.put("mail.smtp.socketFactory.port", "465");
        prop.put("mail.smtp.socketFactory.class", "javax.net.ssl.SSLSocketFactory");

        Session session = Session.getInstance(prop,
                new jakarta.mail.Authenticator() {
                    protected PasswordAuthentication getPasswordAuthentication() {
                        return new PasswordAuthentication(username, password);
                    }
                });

        try {
            MimeBodyPart crimeLogNotiText = new MimeBodyPart();
            crimeLogNotiText.setText("Here is your crime log update. If the file says it needs to be downloaded, open with google docs instead for easy viewing in the future.");

            Multipart multipart = new MimeMultipart();

            MimeBodyPart savedCrimeLogFile = new MimeBodyPart();
            savedCrimeLogFile.attachFile(file);

            multipart.addBodyPart(crimeLogNotiText);
            multipart.addBodyPart(savedCrimeLogFile);

            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(username));
            message.setRecipients(
                    Message.RecipientType.TO,
                    InternetAddress.parse(username)
            );
            message.setSubject("Crime Log Update");

            message.setContent(multipart);
            Transport.send(message);

            System.out.println(" ");
            System.out.println("Email Sent!");

        } catch (MessagingException | IOException e) {
            e.printStackTrace();
        }
    }
}

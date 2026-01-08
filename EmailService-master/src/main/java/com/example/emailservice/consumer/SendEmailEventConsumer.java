package com.example.emailservice.consumer;

import com.example.emailservice.configs.MailConfig;
import com.example.emailservice.dtos.SendEmailEventDto;
import com.example.emailservice.utils.EmailUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;


import javax.mail.Authenticator;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import java.util.Properties;

@Service
public class SendEmailEventConsumer {

    @Autowired
    private MailConfig mailConfig;
    private ObjectMapper objectMapper;

    public SendEmailEventConsumer(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @KafkaListener(topics = "sendEmail", groupId = "emailService")
    public void ListenSendEmailEvent(String message) {
        try {
            System.out.println("Received message: " + message);
            SendEmailEventDto sendEmailEventDto = objectMapper.readValue(message, SendEmailEventDto.class);
            Properties emailProperties = new Properties();
            emailProperties.put("mail.smtp.host", "smtp.gmail.com"); //SMTP Host
            emailProperties.put("mail.smtp.port", "587"); //TLS Port
            emailProperties.put("mail.smtp.auth", "true"); //enable authentication
            emailProperties.put("mail.smtp.starttls.enable", "true"); //e
            emailProperties.put("mail.smtp.starttls.required", "true");
            emailProperties.put("mail.smtp.ssl.protocols", "TLSv1.2");
            emailProperties.put("mail.smtp.user", "testemailforproject35@gmail.com");

            Authenticator auth = new Authenticator() {
                @Override
                protected PasswordAuthentication getPasswordAuthentication() {
                    return new PasswordAuthentication(mailConfig.getUsername() , mailConfig.getPassword());
                }
            };

            Session session = Session.getInstance(emailProperties, auth);
            EmailUtil.sendEmail(session, sendEmailEventDto.getTo(), sendEmailEventDto.getSubject(), sendEmailEventDto.getBody());

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}

package com.hrushikesh.email_delivery_service_v2.clients;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.hrushikesh.email_delivery_service_v2.EmailUtil;
import com.hrushikesh.email_delivery_service_v2.dtos.EmailDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import javax.mail.Authenticator;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import java.util.Properties;

@Component
public class KafkaConsumerClient {

    @Autowired
    private ObjectMapper objectMapper;

    @KafkaListener(topics="Signup", groupId = "emailService")
    public void sendEmail(String message) {
        try {
            System.out.println("Message received from Kafka topic: " + message);
            EmailDTO emailDto = objectMapper.readValue(message, EmailDTO.class);

            Properties props = new Properties();
            props.put("mail.smtp.host", "smtp.gmail.com"); //SMTP Host
            props.put("mail.smtp.port", "587"); //TLS Port
            props.put("mail.smtp.auth", "true"); //enable authentication
            props.put("mail.smtp.starttls.enable", "true"); //enable STARTTLS

            //create Authenticator object to pass in Session.getInstance argument
            Authenticator auth = new Authenticator() {
                //override the getPasswordAuthentication method
                protected PasswordAuthentication getPasswordAuthentication() {
                    return new PasswordAuthentication(emailDto.getFrom(), "wztu ndmu xjwq lqjw");
                }
            };
            Session session = Session.getInstance(props, auth);

            EmailUtil.sendEmail(session, emailDto.getTo(), emailDto.getSubject(), emailDto.getBody());

        } catch (Exception exception) {
            throw new RuntimeException(exception.getMessage());
        }
    }
}

package com.myhotel.template.services;

import com.myhotel.template.config.EmailSenderProperties;
import com.myhotel.template.models.MessageResult;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class EmailSenderService {

    private static final Logger log = LoggerFactory.getLogger(EmailSenderService.class);

    private final EmailSenderProperties properties;

    private static final List<MessageResult> sent_emails = new ArrayList<>();

    public EmailSenderService(EmailSenderProperties properties, EmailTemplateService emailTemplateService) {
        this.properties = properties;
    }

    public MessageResult sendEmail(String from, String to, String subject, String body) {

        log.info("Email preview: {}", body);

        int timeout = properties.getTimeoutSeconds();
        log.info("[EMAIL] Sending with timeout of {} seconds", timeout);

        try {
            Thread.sleep(timeout * 1000L);
        } catch (InterruptedException e) {
            log.error("Email sending interrupted", e);
            Thread.currentThread().interrupt();
            throw new RuntimeException("Email sending interrupted", e);
        }

        MessageResult result = new MessageResult(from,subject,to,body);

        sent_emails.add(result);

        return result;
    }

    public List<MessageResult> getSentEmails() {
        return Collections.unmodifiableList(sent_emails);
    }
}

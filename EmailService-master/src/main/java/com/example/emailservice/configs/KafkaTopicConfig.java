package com.example.emailservice.configs;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KafkaTopicConfig {

    @Bean
    public NewTopic sendEmailTopic() {
        return new NewTopic("sendEmail", 1, (short) 1);
    }
}

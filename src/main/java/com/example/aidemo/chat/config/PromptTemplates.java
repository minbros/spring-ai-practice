package com.example.aidemo.chat.config;

import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PromptTemplates {

    @Bean
    public PromptTemplate shoppingAssistantTemplate() {
        String template = "너는 쇼핑 도우미야. 간결히 답해. 사용자 질문: {question}";
        return new PromptTemplate(template);
    }
}

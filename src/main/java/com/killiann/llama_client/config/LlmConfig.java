package com.killiann.llama_client.config;

import com.killiann.llama_client.service.LlmService;
import com.killiann.llama_client.service.impl.LlamaService;
import com.killiann.llama_client.service.impl.OpenAiService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
@RequiredArgsConstructor
public class LlmConfig {

    @Value("${llm.provider}")
    private String provider;

    @Value("${openai.api.key:}")
    private String openAiKey;

    private final WebClient.Builder builder;

    @Bean
    public LlmService llmService() {
        return switch (provider.toLowerCase()) {
            case "openai" -> new OpenAiService(
                    builder
                            .baseUrl("https://api.openai.com/v1")
                            .defaultHeader("Authorization", "Bearer " + openAiKey)
                            .build()
            );
            case "llama" -> new LlamaService(
                    builder
                            .baseUrl("http://localhost:8080/v1")
                            .build()
            );
            default -> throw new IllegalArgumentException("Unknown provider: " + provider);
        };
    }
}
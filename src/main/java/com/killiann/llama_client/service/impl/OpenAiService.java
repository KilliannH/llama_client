package com.killiann.llama_client.service.impl;

import com.killiann.llama_client.dto.LlmRequest;
import com.killiann.llama_client.dto.LlmResponse;
import com.killiann.llama_client.service.LlmService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Map;

@RequiredArgsConstructor
public class OpenAiService implements LlmService {

    private final WebClient webClient; // configuré pour https://api.openai.com/v1

    @Override
    public LlmResponse complete(LlmRequest request) {
        var apiResponse = webClient.post()
                .uri("/chat/completions")
                .header("Authorization", "Bearer " + System.getenv("OPENAI_API_KEY"))
                .bodyValue(Map.of(
                        "model", "gpt-4o-mini",
                        "messages", java.util.List.of(
                                Map.of("role", "user", "content", request.getPrompt())
                        ),
                        "max_tokens", request.getMaxTokens(),
                        "temperature", request.getTemperature()
                ))
                .retrieve()
                .bodyToMono(Map.class)
                .block();

        LlmResponse response = new LlmResponse();
        response.setOutputs(
                ((java.util.List<Map<String, Object>>) apiResponse.get("choices"))
                        .stream()
                        .map(choice -> (String) ((Map) choice.get("message")).get("content"))
                        .toList()
        );
        return response;
    }
}
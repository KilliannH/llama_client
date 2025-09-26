package com.killiann.llama_client.service.impl;

import com.killiann.llama_client.dto.LlmRequest;
import com.killiann.llama_client.dto.LlmResponse;
import com.killiann.llama_client.service.LlmService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Map;

@RequiredArgsConstructor
public class LlamaService implements LlmService {

    private final WebClient webClient;

    @Override
    public LlmResponse complete(LlmRequest request) {
        var apiResponse = webClient.post()
                .uri("/completions")
                .bodyValue(Map.of(
                        "prompt", request.getPrompt(),
                        "max_tokens", request.getMaxTokens(),
                        "temperature", request.getTemperature(),
                        "top_p", request.getTopP(),
                        "repeat_penalty", request.getRepeatPenalty()
                ))
                .retrieve()
                .bodyToMono(Map.class)
                .block();

        LlmResponse response = new LlmResponse();
        response.setOutputs(
                ((java.util.List<Map<String, Object>>) apiResponse.get("choices"))
                        .stream()
                        .map(choice -> (String) choice.get("text"))
                        .toList()
        );
        return response;
    }
}
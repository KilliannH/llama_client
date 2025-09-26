package com.killiann.llama_client.controller;

import com.killiann.llama_client.dto.LlmRequest;
import com.killiann.llama_client.dto.LlmResponse;
import com.killiann.llama_client.service.LlmService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class LlmController {

    private final LlmService llmService;

    // Retourne juste le texte
    @PostMapping("/ask")
    public LlmResponse ask(@RequestBody LlmRequest request) {
        return llmService.complete(request);
    }
}
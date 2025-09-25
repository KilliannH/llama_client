package com.killiann.llama_client.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LlmRequest {
    private String prompt;
    private int maxTokens = 200;
    private double temperature = 0.7;
}
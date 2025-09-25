package com.killiann.llama_client.dto;

import lombok.Data;

import java.util.List;

@Data
public class LlmResponse {
    private List<String> outputs;
}
package com.killiann.llama_client.service;

import com.killiann.llama_client.dto.LlmRequest;
import com.killiann.llama_client.dto.LlmResponse;

public interface LlmService {
    LlmResponse complete(LlmRequest request);
}
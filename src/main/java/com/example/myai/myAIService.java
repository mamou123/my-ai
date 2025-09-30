package com.example.myai;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import org.springframework.context.annotation.Configuration;
import reactor.core.publisher.Flux;


@Configuration

public interface myAIService {
    @SystemMessage(fromResource = "a.txt")
    String chat(String message);

    @SystemMessage(fromResource = "a.txt")
    Flux<String> chatStream(@MemoryId int memoryId, @UserMessage String message);
}

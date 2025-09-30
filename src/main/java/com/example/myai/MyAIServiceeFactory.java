package com.example.myai;

import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.StreamingChatModel;
import dev.langchain4j.rag.content.retriever.ContentRetriever;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.store.embedding.EmbeddingStore;
import jakarta.annotation.Resource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;




@Configuration

public class MyAIServiceeFactory {
    @Resource
    private ChatModel qwenChatModel;
    @Resource
    private StreamingChatModel qwenStreamingChatModel;

    @Resource
    private ContentRetriever contentRetriever;
    private EmbeddingStore<TextSegment> qwenTextSegmentStore;
    @Bean
    public myAIService myAIService(){
        ChatMemory chatMemory = MessageWindowChatMemory.withMaxMessages(10);

        myAIService myAIService = AiServices.builder(myAIService.class)
                .chatModel(qwenChatModel)
                .chatMemory(chatMemory)
                .streamingChatModel(qwenStreamingChatModel) //流式输出
                .chatMemoryProvider(memoryId -> MessageWindowChatMemory.withMaxMessages(10)) //每个会话独立存储
                .build();
        return myAIService;

    }
}

package com.example.myai.config;

import dev.langchain4j.rag.content.retriever.ContentRetriever;

import dev.langchain4j.store.embedding.EmbeddingStore;
import dev.langchain4j.store.embedding.inmemory.InMemoryEmbeddingStore;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class LangChain4jConfig {

    // 已解决的ContentRetriever Bean


    // 新增：EmbeddingStore的Bean（内存实现）
    @Bean
    public EmbeddingStore<?> embeddingStore() {
        // InMemoryEmbeddingStore是通用的内存实现，支持泛型
        return new InMemoryEmbeddingStore<>();
    }
}
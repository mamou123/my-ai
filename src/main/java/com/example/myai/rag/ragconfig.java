package com.example.myai.rag;

import dev.langchain4j.data.document.Document;
import dev.langchain4j.data.document.loader.FileSystemDocumentLoader;
import dev.langchain4j.data.document.splitter.DocumentByParagraphSplitter;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.rag.content.retriever.ContentRetriever;
import dev.langchain4j.rag.content.retriever.EmbeddingStoreContentRetriever;
import dev.langchain4j.store.embedding.EmbeddingStore;
import dev.langchain4j.store.embedding.EmbeddingStoreIngestor;
import jakarta.annotation.Resource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class ragconfig {
    @Resource
    private EmbeddingModel qwenEmbeddingModel;

    @Resource
    private EmbeddingStore<TextSegment> qwenTextSegmentStore;


    @Bean
    public ContentRetriever contentRetriever() {
        //1. 加载文档
        // 单个文件用 loadDocument()，返回 Document 类型
        List<Document> documents = FileSystemDocumentLoader.loadDocuments("src/main/java/com/example/myai");
        //2. 文档切割，最大1000个字符，最多重叠200个字符
        DocumentByParagraphSplitter documentByParagraphSplitter =
                new DocumentByParagraphSplitter(1000,200);
        //3.自定义文档加载器，把文档转化为向量并保存到向量数据库
        EmbeddingStoreIngestor ingestor = EmbeddingStoreIngestor.builder()
                .documentSplitter(documentByParagraphSplitter)
                .textSegmentTransformer(textSegment -> TextSegment.from(textSegment.metadata().getString("file_name")+
                        "\n" + textSegment.text(), textSegment.metadata()))
                .embeddingModel(qwenEmbeddingModel)
                .embeddingStore(qwenTextSegmentStore)
                .build();
        //加载文档
        ingestor.ingest(documents);
        //4. 自定义内容加载器
        EmbeddingStoreContentRetriever contentRetriever = EmbeddingStoreContentRetriever.builder()
                .embeddingStore(qwenTextSegmentStore)
                .embeddingModel(qwenEmbeddingModel)
                .maxResults(5)
                .minScore(0.8)
                .build();
        return contentRetriever;
    }
}
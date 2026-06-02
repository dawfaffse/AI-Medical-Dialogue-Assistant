package com.atguiau.java.ai.langchain4j.config;

import com.atguiau.java.ai.langchain4j.store.MongoChatMemoryStore;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.memory.chat.ChatMemoryProvider;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.openai.OpenAiStreamingChatModel;
import dev.langchain4j.rag.content.retriever.ContentRetriever;
import dev.langchain4j.rag.content.retriever.EmbeddingStoreContentRetriever;
import dev.langchain4j.store.embedding.EmbeddingStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;

@Configuration
public class XiaoyiAgentConfig {

    @Autowired
    private MongoChatMemoryStore mongoChatMemoryStore;

    @Autowired
    private EmbeddingStore<TextSegment> embeddingStore;


    @Autowired
    private EmbeddingModel embeddingModel;



    @Bean
    public ChatMemoryProvider chatMemoryProvider() {
        return memoryId -> MessageWindowChatMemory.builder()
                .id(memoryId)
                .maxMessages(20)
                .chatMemoryStore(mongoChatMemoryStore)
                .build();
    }

//    @Bean
//    public ContentRetriever contentRetrieverXiaoyi() {
//        // 文档路径请确保真实存在
//        Document document1 = FileSystemDocumentLoader.loadDocument("F:/knowledge/医院信息.md");
//        Document document2 = FileSystemDocumentLoader.loadDocument("F:/knowledge/科室信息.md");
//        Document document3 = FileSystemDocumentLoader.loadDocument("F:/knowledge/神经内科.md");
//
//        List<Document> documents = Arrays.asList(document1, document2, document3);
//
//        // 2. 创建内存向量存储
//        InMemoryEmbeddingStore<TextSegment> embeddingStore = new InMemoryEmbeddingStore<>();
//
//        // 3. 使用默认解析器、分割器、向量模型 处理文档并入库
//        EmbeddingStoreIngestor.ingest(documents, embeddingStore);
//
//        // 4. 构建并返回检索器
//        return EmbeddingStoreContentRetriever.from(embeddingStore);
//
//    }

    @Bean
    public ContentRetriever contentRetrieverXiaoyiPinckney() {




        return EmbeddingStoreContentRetriever
                .builder()


                .embeddingModel(embeddingModel) // 必须，所以之前你null会报错
                .embeddingStore(embeddingStore)
                .maxResults(1)
                .minScore(0.8)
                .build();



    }

    @Bean
    public OpenAiStreamingChatModel streamingOpenAiChatModel() {
        return OpenAiStreamingChatModel.builder()
                .apiKey("sk-f474787d5d9143539e7736aa353808a7")
                .modelName("deepseek-v4-pro")
                .baseUrl("https://api.deepseek.com")
                .timeout(Duration.ofSeconds(100))
                .logRequests(true)
                .logResponses(true)
                .build();
    }


}


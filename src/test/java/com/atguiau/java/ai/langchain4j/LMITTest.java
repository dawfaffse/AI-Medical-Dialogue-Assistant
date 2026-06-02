package com.atguiau.java.ai.langchain4j;

import com.atguiau.java.ai.langchain4j.assistant.DujiaoshouAssistant;
import com.atguiau.java.ai.langchain4j.entity.Appointment;
import com.atguiau.java.ai.langchain4j.service.AppointmentService;
import dev.langchain4j.data.document.Document;
import dev.langchain4j.data.document.loader.FileSystemDocumentLoader;
import dev.langchain4j.data.embedding.Embedding;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.ollama.OllamaChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.model.output.Response;
import dev.langchain4j.store.embedding.EmbeddingStore;
import dev.langchain4j.store.embedding.EmbeddingStoreIngestor;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import reactor.core.publisher.Flux;

import java.util.Arrays;
import java.util.List;

@SpringBootTest
public class LMITTest {

    @Autowired
    private OpenAiChatModel openAiChatModel;

    @Test
    public void testGPTDemo2() {
        String answer = openAiChatModel.generate("你好");
        System.out.println("DeepSeek 回复：" + answer);
    }

//    @Autowired
//    private OllamaChatModel ollamaChatModel;
//
//    @Test
//    public void testOllamaChat() {
//        String answer = ollamaChatModel.generate("你好");
//        System.out.println("Ollama 本地模型回复：" + answer);
//    }

    @Autowired
    private DujiaoshouAssistant assistant;

    @Test
    public void testAssistantChat() {
        // 同一个 memoryId 实现会话记忆 + MongoDB 持久化
        String sessionId = "user_003";

        Flux<String>  res1 = assistant.chat(1L, "你是谁");
        System.out.println("第一轮：" + res1);

    }

    @Autowired
    private AppointmentService appointmentService;

    @Test
    public void testAssistant() {
        Appointment appointment = new Appointment();
        appointment.setUsername("王淼");
        appointment.setDate("2025年5月31号");
        appointment.setTime("上午");
        appointment.setDoctorName("神经内科");


        appointmentService.getOne(appointment);
    }

    @Autowired
    private EmbeddingStore embeddingStore;
    @Autowired
    private EmbeddingModel embeddingModel;

    @Test
    public void testUploadKnowledgeLibrary() {
   //使用FileSystemDocumentLoader读取指定目录下的知识库文档
    // 并使用默认的文档解析器对文档进行解析
        Document document1 = FileSystemDocumentLoader.loadDocument("F:/knowledge/医院信息.md");

        List<Document> documents = Arrays.asList(document1);
        //文本向量化并存入向量数据库：将每个片段进行向量化，得到一个嵌入向量
        EmbeddingStoreIngestor
                .builder()
                .embeddingStore(embeddingStore)
                .embeddingModel(embeddingModel)

                .build()
                .ingest(documents);

    }









        @Test
      public  void testOnlyEmbedding() {
            String text = "测试向量化";
            try {
                // 正确写法：先获取 Response，再用 .content() 取出 Embedding
                Response<Embedding> embed = embeddingModel.embed("你好");
                System.out.println("向量维度：" + embed.content().vector().length);
                System.out.println("向量输出：" + embed.toString());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }


}
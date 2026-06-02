package com.atguiau.java.ai.langchain4j.controller;


import com.atguiau.java.ai.langchain4j.assistant.DujiaoshouAssistant;
import com.atguiau.java.ai.langchain4j.bean.ChatForm;
import com.atguiau.java.ai.langchain4j.config.XiaoyiAgentConfig;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

import java.io.IOException;
import java.nio.file.Files;

@Tag(name = "小伊智能助手")
@RestController
@RequestMapping("/xiaozhi")
public class XiaoyiController {
    @Autowired
    private DujiaoshouAssistant assistant;

    @PostMapping(value = "/chat", produces = "text/stream;charset=utf-8")
    public Flux<String> chat(@RequestBody ChatForm chatForm) {
       return assistant.chat(chatForm.getMemoryId(),chatForm.getMessage());
    }

    @GetMapping("/test-prompt")
    public String testPrompt() throws IOException {
        ClassPathResource resource = new ClassPathResource("dujiaoshou-template.txt");
        return Files.readString(resource.getFile().toPath());
    }
}

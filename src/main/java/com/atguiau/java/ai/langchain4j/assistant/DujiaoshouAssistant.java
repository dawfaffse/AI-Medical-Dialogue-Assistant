package com.atguiau.java.ai.langchain4j.assistant;

import dev.langchain4j.service.MemoryId;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.spring.AiService;
import dev.langchain4j.service.spring.AiServiceWiringMode;
import reactor.core.publisher.Flux;

import static dev.langchain4j.service.spring.AiServiceWiringMode.EXPLICIT;


@AiService(

        //chatModel = "openAiChatModel" ,
        streamingChatModel = "streamingOpenAiChatModel",
        wiringMode = EXPLICIT,
        chatMemoryProvider =  "chatMemoryProvider",

        tools = "calculatorTools",
        contentRetriever = "contentRetrieverXiaoyiPinckney"
)

public interface DujiaoshouAssistant {

    @SystemMessage(fromResource = "dujiaoshou-template.txt")
    Flux<String> chat(@MemoryId Long memoryId , @UserMessage String userMessage);


}

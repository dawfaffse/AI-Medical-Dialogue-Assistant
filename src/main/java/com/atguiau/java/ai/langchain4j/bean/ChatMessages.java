package com.atguiau.java.ai.langchain4j.bean;

import lombok.Data;

@Data
public class ChatMessages {
    private Long memoryId;
    private String content; // 存储序列化后的JSON字符串

}
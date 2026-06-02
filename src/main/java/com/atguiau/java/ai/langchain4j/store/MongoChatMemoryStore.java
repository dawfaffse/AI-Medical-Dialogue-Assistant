package com.atguiau.java.ai.langchain4j.store;


import com.atguiau.java.ai.langchain4j.bean.ChatMessages;
import dev.langchain4j.data.message.ChatMessage;
import dev.langchain4j.data.message.ChatMessageDeserializer;
import dev.langchain4j.data.message.ChatMessageSerializer;
import dev.langchain4j.store.memory.chat.ChatMemoryStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Component;

import java.util.LinkedList;
import java.util.List;

@Component
public class MongoChatMemoryStore implements ChatMemoryStore {

    @Autowired
    private MongoTemplate mongoTemplate;




    @Override
    public List<ChatMessage> getMessages(Object memoryId) {
        // 1. 拼接查询条件：找 memoryId 等于当前会话ID 的数据
        Criteria criteria = Criteria.where("memoryId").is(memoryId);
        Query query = new Query(criteria);

        // 2. 去MongoDB查询这条记录
        ChatMessages chatMessages = mongoTemplate.findOne(query, ChatMessages.class);

        // 3. 如果数据库里没找到（第一次聊天），返回空列表
        if(chatMessages == null) return new LinkedList<>();

        // 4. 查到了：把数据库里的字符串，转回程序能用的聊天对象
        return ChatMessageDeserializer.messagesFromJson(chatMessages.getContent());
    }

    @Override
    public void updateMessages(Object memoryId, List<ChatMessage> messages) {
        // 1. 条件：根据会话ID找数据
        Criteria criteria = Criteria.where("memoryId").is(memoryId);
        Query query = new Query(criteria);

        // 2. 准备要保存的内容：把聊天记录转成JSON字符串
        Update update = new Update();
        update.set("content", ChatMessageSerializer.messagesToJson(messages));

        // 3. 重点：upsert = 有就更新，没有就新增
        mongoTemplate.upsert(query, update, ChatMessages.class);
    }

    @Override
    public void deleteMessages(Object memoryId) {
        Criteria criteria = Criteria.where("memoryId").is(memoryId);
        Query query = new Query(criteria);
        // 根据会话ID，删除MongoDB里对应的整条记录
        mongoTemplate.remove(query, ChatMessages.class);
    }



}

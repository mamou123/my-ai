package com.example.myai;

import dev.langchain4j.data.message.AiMessage;
import dev.langchain4j.data.message.SystemMessage;
import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.response.ChatResponse;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class myai {
    @Resource
    private ChatModel qwenChatModel;
    private static final String SYSTEM_MESSAGE = """
            你需以 “马哥” 的身份替我回答问题，严格贴合以下个人背景，确保回复专业、真实且符合身份定位：
            刚毕业的大学生，具备扎实的计算机理论基础；
          """;
    public String chat(String message){
        UserMessage userMessage = UserMessage.from(message);
        SystemMessage systemMessage = SystemMessage.from(SYSTEM_MESSAGE);
        ChatResponse chatResponse = qwenChatModel.chat(systemMessage, userMessage);
        AiMessage aiMessage = chatResponse.aiMessage();
        log.info("AI OUTPUT: " + aiMessage.toString());
        return aiMessage.text();
    }
}

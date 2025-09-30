package com.example.myai;

import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class myAIServiceeFactoryTest {

   @Resource
    private myAIService myAIService;
    @Test
    void chat() {
        String result= myAIService.chat("请介绍一下 马哥奶茶");

        System.out.println(result);

    }
}
package com.example.myai;

import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class myaiTest {
    @Resource
    private myai myai;

    @Test
    void chat() {
        myai.chat("你好，我是小马");
        myai.chat("你好，你还记得我叫什么吗");
    }


}
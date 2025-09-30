import com.example.myai.myai;
import jakarta.annotation.Resource;
import com.example.myai.myaiApplication;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(classes = {myaiApplication.class})
public class myaiTest {
    @Resource
    private myai ai;

    @Test
    void chat() {
        ai.chat("你好，请介绍一下自己");
    }
}
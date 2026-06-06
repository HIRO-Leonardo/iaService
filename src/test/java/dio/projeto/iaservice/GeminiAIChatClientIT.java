package dio.projeto.iaservice;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.google.genai.GoogleGenAiChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import static org.assertj.core.api.Assertions.assertThat;
@SpringBootTest
@EnabledIfEnvironmentVariable(named = "GEMINIAI_API_KEY", matches = ".+")
public class GeminiAIChatClientIT {
    @Autowired
    GoogleGenAiChatModel googleGenAiChatModel;

    @Test
    void should_executeSum_when_prompted(){
        var chatClient = ChatClient.builder(googleGenAiChatModel).defaultSystem("Voce e um matematico").build();
        var response = chatClient.prompt("Some 10 mais 20. Depois subtraia 30 do resultado anterior. exiba apenas o resultado")
                .call().content();

        assertThat(response).isEqualTo("0");
        System.out.println(response);


    }

}

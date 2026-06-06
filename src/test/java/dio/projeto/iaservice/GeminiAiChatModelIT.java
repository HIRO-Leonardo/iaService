package dio.projeto.iaservice;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.springframework.ai.google.genai.GoogleGenAiChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@EnabledIfEnvironmentVariable(named = "GEMINIAI_API_KEY", matches = ".+")
public class GeminiAiChatModelIT {
    @Autowired
    GoogleGenAiChatModel chatModel;


    @Test
    void should_receiveResponse_when_chatmodelischamed(){

        var response = chatModel.call("Gere um registo de budgeting, com descricao de gastos, valor em reais e local");


        assertThat(response).isNotEmpty();
        System.out.println(response);
    }

}

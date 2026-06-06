package dio.projeto.iaservice.controller;

import org.springframework.ai.google.genai.GoogleGenAiChatModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class IaServiceController {
    private final GoogleGenAiChatModel googleGenAiChatModel;

    public IaServiceController(GoogleGenAiChatModel googleGenAiChatModel) {
        this.googleGenAiChatModel = googleGenAiChatModel;
    }

    @GetMapping("/chat-model")
    String chat(String msg){
        return this.googleGenAiChatModel.call(msg);
    }
}

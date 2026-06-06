package dio.projeto.iaservice.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ChatClientController {

    private final ChatClient chatClient;

    public ChatClientController(@Qualifier("googleGenAiChatClient") ChatClient chatClient) {
        this.chatClient = chatClient;
    }
    @GetMapping("/chat-client")
    String chat(String msg){
        return this.chatClient.prompt().user(msg).call().content();
    }

}

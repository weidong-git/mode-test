package site.weidong.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.context.annotation.Profile;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import site.weidong.agent.DongDongAgent;
import site.weidong.model.ChatForm;

@Tag(name = "乐乐小智")
@RestController
@RequestMapping("/xiaozhi")
@Profile("full")
public class DongDongController {

    @Autowired
    private DongDongAgent dongDongAgent;

    @Operation(summary = "对话")
    @PostMapping("/chat")
    public Flux<String> chat(@RequestBody ChatForm chatForm) {
        return dongDongAgent.chat(chatForm.getMemoryId(), chatForm.getMessage());
    }
}

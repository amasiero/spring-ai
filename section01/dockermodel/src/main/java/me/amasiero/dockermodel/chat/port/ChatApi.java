package me.amasiero.dockermodel.chat.port;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RequestMapping("/api")
public interface ChatApi {

    @GetMapping("/chat")
    String chat(@RequestParam("message") String message);

}

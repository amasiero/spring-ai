package me.amasiero.springai.chat.port;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RequestMapping("/api")
public interface PromptTemplateApi {

    @GetMapping("/email")
    String emailResponse(@RequestParam("customerName") String customerName,
                @RequestParam("customerMessage") String customerMessage);
}

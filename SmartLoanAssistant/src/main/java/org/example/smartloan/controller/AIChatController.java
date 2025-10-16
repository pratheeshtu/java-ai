package org.example.smartloan.controller;

import org.example.smartloan.service.AIChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.HashMap;

@RestController
@RequestMapping("/api/ai")
public class AIChatController {
    @Autowired
    private AIChatService aiChatService;

   /* @PostMapping("/chat")
    public Map<String, String> chat(@RequestBody Map<String, String> request) {
        String userQuery = request.get("query");
        String response = aiChatService.getAIResponse(userQuery);
        Map<String, String> result = new HashMap<>();
        result.put("response", response);
        return result;
    }
    */
   @PostMapping("/chat")
    public Map<String, String> chat(@RequestBody String userQuery) {
        String response = aiChatService.getAIResponse(userQuery);
        Map<String, String> result = new HashMap<>();
        result.put("response", response);
        return result;
    }

}

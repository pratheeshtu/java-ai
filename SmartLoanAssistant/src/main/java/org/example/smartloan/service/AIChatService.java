package org.example.smartloan.service;

import dev.langchain4j.data.message.ChatMessage;
import dev.langchain4j.data.message.UserMessage;
import org.example.smartloan.entity.LoanPolicyText;
import org.example.smartloan.repository.LoanPolicyTextRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import dev.langchain4j.model.openai.OpenAiChatModel;

import java.util.ArrayList;
import java.util.List;

@Service
public class AIChatService {
    @Autowired
    private LoanPolicyTextRepository repository;
    private final OpenAiChatModel llm;
     @Autowired
    public AIChatService(OpenAiChatModel llm){
        this.llm = llm;
    }
    public String getAIResponse(String userQuery) {
       //Fetch relevant policy text (simple keyword search for demo)
        System.out.println("Getting from repository..");
        List<LoanPolicyText> policies = repository.findRelevantPolicies(userQuery);
        StringBuilder context = new StringBuilder();
        System.out.println("policies.iterating..");
        for (LoanPolicyText policy : policies) {
            context.append(policy.getPolicyText()).append("\n");
        }
        String prompt = "Context: " + context + "\nQuestion: " + userQuery + "\nAnswer:";
        System.out.println("Prompt: " + prompt);
       // return llm.generate(prompt).getBestResponse().getText().trim();
        List<ChatMessage> messages = new ArrayList<>();
        messages.add(UserMessage.from(prompt));
        return llm.chat(messages).aiMessage().text();
    }
}

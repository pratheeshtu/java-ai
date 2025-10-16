package org.example.smartloan.config;

import dev.langchain4j.model.openai.OpenAiChatModel;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class LlmConfig {
    @Value("${hugging.face.api.key}")
    private String hugKey;

    @Bean
    public OpenAiChatModel llm() {

        String huggingFaceApiKey = System.getenv("HF_API_KEY");
        if (huggingFaceApiKey == null ) {
            System.out.println("Hugging Face API Key is null..."+hugKey);
            System.setProperty("HF_API_KEY", hugKey);
        }
        System.out.println("Hugging Face API Key: " + System.getProperty("HF_API_KEY"));
        // Define the model ID. For conversational context, a model like Llama 3 is suitable.
        String modelId = "meta-llama/Meta-Llama-3-8B-Instruct";

        // Create an instance of HuggingFaceChatModel with your API key and model ID
        return OpenAiChatModel.builder()
                .apiKey(System.getProperty("HF_API_KEY"))
                .baseUrl("https://router.huggingface.co/v1")
               // .modelName("HuggingFaceTB/SmolLM3-3B:hf-inference")
                .modelName("deepseek-ai/DeepSeek-V3.2-Exp:novita")
                .build();
    }
}

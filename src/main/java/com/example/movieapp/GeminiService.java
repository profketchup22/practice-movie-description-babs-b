package com.example.movieapp;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.stereotype.Service;

@Service
public class GeminiService {

    private final Client client;

    public GeminiService() {
        Dotenv dotenv = Dotenv.configure().filename("app.env").load();
        String apiKey = dotenv.get("GOOGLE_API_KEY");
        this.client = Client.builder().apiKey(apiKey).build();
    }

    public String generateDescription(String movieTitle) {
        String prompt = "Write a short, engaging 2-3 sentence movie description for a movie titled \"" + movieTitle + "\". Do not include the title itself in the description.";
        GenerateContentResponse response = client.models.generateContent("gemini-3.5-flash", prompt, null);
        return response.text();
    }
}
package com.example.azure_sentiment;

import com.azure.ai.textanalytics.TextAnalyticsClient;
import com.azure.ai.textanalytics.models.DocumentSentiment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
public class SentimentController {

    private final TextAnalyticsClient client;

    public SentimentController(TextAnalyticsClient client) {
        this.client = client;
    }

    @GetMapping("/api/sentiment")
    public Map<String, Object> analyze(
            @RequestParam String text,
            @RequestParam(defaultValue = "en") String lang) {

        DocumentSentiment doc = client.analyzeSentiment(text, lang);

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("text", text);
        result.put("language", lang);
        result.put("sentiment", doc.getSentiment().toString());
        result.put("positive", doc.getConfidenceScores().getPositive());
        result.put("neutral", doc.getConfidenceScores().getNeutral());
        result.put("negative", doc.getConfidenceScores().getNegative());
        return result;
    }
}

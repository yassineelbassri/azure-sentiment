package com.example.azure_sentiment;

import com.azure.ai.textanalytics.TextAnalyticsClient;
import com.azure.ai.textanalytics.TextAnalyticsClientBuilder;
import com.azure.core.credential.AzureKeyCredential;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AzureLanguageConfig {

    @Bean
    public TextAnalyticsClient textAnalyticsClient() {
        String endpoint = System.getenv("AZURE_LANGUAGE_ENDPOINT");
        String key = System.getenv("AZURE_LANGUAGE_KEY");

        if (endpoint == null || key == null) {
            throw new IllegalStateException(
                    "Variables AZURE_LANGUAGE_ENDPOINT et AZURE_LANGUAGE_KEY manquantes");
        }

        return new TextAnalyticsClientBuilder()
                .endpoint(endpoint)
                .credential(new AzureKeyCredential(key))
                .buildClient();
    }
}

package com.neeraj.ainewsapp.client;

import com.neeraj.ainewsapp.dto.Article;
import com.neeraj.ainewsapp.dto.OllamaRequest;
import com.neeraj.ainewsapp.dto.OllamaResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
@Slf4j
public class OllamaClient {

    @Value("${ollama.base.url}")
    private String baseUrl;

    @Value("${ollama.mistral.model}")
    private String ollamaModel;

    public OllamaResponse generateSummary(List<Article> articles, Boolean isRender) {
        final RestTemplate restTemplate = new RestTemplate();
        final String prompt = isRender ? buildHtmlPrompt(articles) : buildJsonPrompt(articles);
        final OllamaRequest requestPayload = OllamaRequest.builder()
                .prompt(prompt)
                .model(ollamaModel)
                .stream(false)
                .build();

        final HttpEntity<OllamaRequest> requestEntity = getHttpEntity(requestPayload);
        final ResponseEntity<OllamaResponse> responseEntity = restTemplate.postForEntity(baseUrl, requestEntity, OllamaResponse.class);
        log.info("Ollama Response: {}", responseEntity.getBody());
        return responseEntity.getBody();
    }

    private HttpEntity<OllamaRequest> getHttpEntity(OllamaRequest requestPayload) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        return new HttpEntity<>(requestPayload, headers);
    }

    private String buildJsonPrompt(List<Article> articles) {
        final StringBuilder promptBuilder = new StringBuilder();

        promptBuilder.append("You are a professional news summarizer. Generate a structured news brief in plain text format.\n\n");
        promptBuilder.append("FORMATTING RULES:\n");
        promptBuilder.append("1. Start with 'OVERVIEW:' followed by a 2-3 sentence summary\n");
        promptBuilder.append("2. Create numbered sections (1., 2., 3., etc.) for each major topic\n");
        promptBuilder.append("3. Each section format:\n");
        promptBuilder.append("   [NUMBER]. [TOPIC HEADING IN CAPS]\n");
        promptBuilder.append("   • [Key point 1]\n");
        promptBuilder.append("   • [Key point 2]\n");
        promptBuilder.append("   • [Key point 3]\n\n");
        promptBuilder.append("4. Group related articles under common topics\n");
        promptBuilder.append("5. Use bullet points (•) for details\n");
        promptBuilder.append("6. Maximum 8 sections, under 500 words total\n");
        promptBuilder.append("7. No markdown formatting, just plain text with bullets\n\n");
        promptBuilder.append("EXAMPLE OUTPUT:\n");
        promptBuilder.append("OVERVIEW:\n");
        promptBuilder.append("Today's news highlights major developments in politics, technology, and sports...\n\n");
        promptBuilder.append("1. POLITICAL DEVELOPMENTS\n");
        promptBuilder.append("   • Congress debates healthcare reform legislation\n");
        promptBuilder.append("   • Supreme Court announces decision on key case\n\n");
        promptBuilder.append("2. TECHNOLOGY NEWS\n");
        promptBuilder.append("   • Major tech company announces new product\n");
        promptBuilder.append("   • Cybersecurity concerns raised by experts\n\n");
        promptBuilder.append("---\n\n");
        promptBuilder.append("SOURCE ARTICLES:\n\n");

        int count = 1;
        for (Article article : articles) {
            promptBuilder.append(count++).append(". ");
            promptBuilder.append(article.getTitle()).append("\n");
            if (article.getDescription() != null && !article.getDescription().trim().isEmpty()) {
                promptBuilder.append("   Description: ").append(article.getDescription()).append("\n");
            }
            if (article.getContent() != null && !article.getContent().trim().isEmpty()) {
                promptBuilder.append("   Content: ").append(article.getContent()).append("\n");
            }
            promptBuilder.append("\n");
        }

        promptBuilder.append("---\n\n");
        promptBuilder.append("Generate the structured news brief now:");

        return promptBuilder.toString();
    }

    private String buildHtmlPrompt(List<Article> articles) {
        final StringBuilder promptBuilder = new StringBuilder();

        promptBuilder.append("You are a professional news summarizer. Generate a complete, ready-to-render HTML page.\n\n");
        promptBuilder.append("CRITICAL REQUIREMENTS:\n");
        promptBuilder.append("1. Output ONLY pure HTML code - NO markdown, NO code blocks, NO explanations, NO comments\n");
        promptBuilder.append("2. Start directly with <!DOCTYPE html> - nothing before it\n");
        promptBuilder.append("3. Fill in ALL content - NO placeholders like '...', '<!-- comments -->', or '[Date]'\n");
        promptBuilder.append("4. Use actual news content from the articles provided below\n");
        promptBuilder.append("5. DO NOT include HTML comments - write actual content only\n");
        promptBuilder.append("6. Use today's date in this format: December 7, 2024\n\n");
        promptBuilder.append("CONTENT STRUCTURE:\n");
        promptBuilder.append("- Header (e.g., 'Daily News Brief - December 7, 2024')\n");
        promptBuilder.append("- Overview section: Write 2-3 sentences summarizing the main news themes\n");
        promptBuilder.append("- 5-8 topic sections, each with:\n");
        promptBuilder.append("  * Numbered heading (e.g., '1. Politics', '2. Technology')\n");
        promptBuilder.append("  * 2-4 bullet points with actual news details from the articles\n");
        promptBuilder.append("- Group related articles under same topic\n\n");
        promptBuilder.append("STYLING (use inline styles):\n");
        promptBuilder.append("- body: margin: 0; padding: 20px; font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Arial, sans-serif; background: #f5f5f5; max-width: 900px; margin: 0 auto;\n");
        promptBuilder.append("- header: background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); color: white; padding: 30px; text-align: center; border-radius: 10px; margin-bottom: 30px; font-size: 28px; font-weight: bold;\n");
        promptBuilder.append("- .overview: background: white; padding: 25px; border-radius: 10px; box-shadow: 0 2px 10px rgba(0,0,0,0.1); margin-bottom: 20px; line-height: 1.6;\n");
        promptBuilder.append("- .section: background: white; padding: 25px; border-radius: 10px; box-shadow: 0 2px 10px rgba(0,0,0,0.1); margin-bottom: 20px;\n");
        promptBuilder.append("- h2: color: #2c3e50; margin: 0 0 15px 0; font-size: 22px;\n");
        promptBuilder.append("- h3: color: #34495e; margin: 0 0 15px 0; font-size: 20px; border-bottom: 2px solid #667eea; padding-bottom: 10px;\n");
        promptBuilder.append("- ul: margin: 0; padding-left: 0; list-style: none;\n");
        promptBuilder.append("- li: padding: 8px 0 8px 25px; position: relative; line-height: 1.5;\n");
        promptBuilder.append("- li::before: content: '●'; color: #667eea; font-size: 12px; position: absolute; left: 0;\n\n");
        promptBuilder.append("---\n\n");
        promptBuilder.append("SOURCE ARTICLES TO SUMMARIZE:\n\n");

        int count = 1;
        for (Article article : articles) {
            promptBuilder.append(count++).append(". ");
            promptBuilder.append("Title: ").append(article.getTitle()).append("\n");
            if (article.getDescription() != null && !article.getDescription().trim().isEmpty()) {
                promptBuilder.append("   Description: ").append(article.getDescription()).append("\n");
            }
            if (article.getContent() != null && !article.getContent().trim().isEmpty()) {
                promptBuilder.append("   Content: ").append(article.getContent()).append("\n");
            }
            promptBuilder.append("\n");
        }

        promptBuilder.append("---\n\n");
        promptBuilder.append("Generate the complete HTML now with actual content (NO placeholders, NO comments, NO markdown):");

        return promptBuilder.toString();
    }
}

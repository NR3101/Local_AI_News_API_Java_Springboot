package com.neeraj.ainewsapp.service;

import com.neeraj.ainewsapp.client.NewsApiClient;
import com.neeraj.ainewsapp.client.OllamaClient;
import com.neeraj.ainewsapp.dto.NewsApiResponse;
import com.neeraj.ainewsapp.dto.NewsSummaryResponse;
import com.neeraj.ainewsapp.dto.OllamaResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@Slf4j
@RequiredArgsConstructor
public class NewsBriefService {

    private final NewsApiClient newsApiClient;
    private final OllamaClient ollamaClient;

    @Cacheable(value = "newsBrief", key = "#root.method.name + '_' + #isRender")
    public NewsSummaryResponse generateGeneralNewsBrief(boolean isRender) {
        NewsApiResponse newsApiResponse = newsApiClient.getTopHeadlines();
        log.info("Requesting summary for {} articles", newsApiResponse.getArticles().size());

        OllamaResponse ollamaResponse = ollamaClient.generateSummary(newsApiResponse.getArticles(), isRender);

        return NewsSummaryResponse.builder()
                .summary(ollamaResponse.getResponse())
                .createdAt(LocalDateTime.now())
                .build();
    }
}

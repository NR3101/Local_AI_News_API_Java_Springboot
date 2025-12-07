package com.neeraj.ainewsapp.client;

import com.neeraj.ainewsapp.dto.NewsApiResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@Service
@Slf4j
public class NewsApiClient {

    @Value("${news.api.key}")
    private String apiKey;

    @Value("${news.api.base.url}")
    private String baseUrl;

    @Value("${news.api.default.country}")
    private String defaultCountry;

    @Value("${news.api.url.content.top.headlines}")
    private String topHeadlinesUrl;


    public NewsApiResponse getTopHeadlines() {
        final RestTemplate restTemplate = new RestTemplate();
        String topHeadlinesUrl = buildTopHeadlinesUrl();

        NewsApiResponse response = restTemplate.getForObject(topHeadlinesUrl, NewsApiResponse.class);
        log.info("Response: {}", response);
        return response;
    }

    private String buildTopHeadlinesUrl() {
        String baseUrl = this.baseUrl + this.topHeadlinesUrl;

        String urlWithParams = UriComponentsBuilder.fromUri(URI.create(baseUrl))
                .queryParam("country", defaultCountry)
                .queryParam("apiKey", apiKey)
                .toUriString();

        log.info("Built URL: {}", urlWithParams);
        return urlWithParams;
    }
}

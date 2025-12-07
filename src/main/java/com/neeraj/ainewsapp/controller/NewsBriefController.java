package com.neeraj.ainewsapp.controller;

import com.neeraj.ainewsapp.dto.NewsSummaryResponse;
import com.neeraj.ainewsapp.service.NewsBriefService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/news-brief")
@RequiredArgsConstructor
public class NewsBriefController {

    private final NewsBriefService newsBriefService;

    @GetMapping(value = "/general-brief", produces = MediaType.APPLICATION_JSON_VALUE)
    public NewsSummaryResponse generalBrief() {
        return newsBriefService.generateGeneralNewsBrief(false);
    }

    @GetMapping(value = "/general-brief/render", produces = MediaType.TEXT_HTML_VALUE)
    public ResponseEntity<String> generalBriefRender() {
        final NewsSummaryResponse response = newsBriefService.generateGeneralNewsBrief(true);
        // Return the HTML directly without any substring manipulation
        return ResponseEntity.ok()
                .contentType(MediaType.TEXT_HTML)
                .body(response.getSummary());
    }
}

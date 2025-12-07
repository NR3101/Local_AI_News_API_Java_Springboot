package com.neeraj.ainewsapp.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OllamaRequest {
    private String prompt;
    private String model;
    private Boolean stream;
}

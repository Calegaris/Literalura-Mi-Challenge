package com.alura.literalura.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class GutendexResponse {
    private int count;
    private List<BookDTO> results;

    // Getters y Setters
    public int getCount() {
        return count;
    }
    public void setCount(int count) {
        this.count = count;
    }

    public List<BookDTO> getResults() {
        return results;
    }
    public void setResults(List<BookDTO> results) {
        this.results = results;
    }
}


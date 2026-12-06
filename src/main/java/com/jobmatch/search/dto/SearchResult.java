package com.jobmatch.search.dto;

import java.util.Map;

public record SearchResult(String text, Map<String, Object> metadata, Double score) {}

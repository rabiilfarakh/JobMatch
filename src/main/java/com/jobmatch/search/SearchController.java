package com.jobmatch.search;

import com.jobmatch.common.model.DocumentType;
import com.jobmatch.search.dto.SearchResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/search")
public class SearchController {

    private final SearchService searchService;

    public SearchController(SearchService searchService) {
        this.searchService = searchService;
    }

    @GetMapping
    public List<SearchResult> search(@RequestParam String q,
                                     @RequestParam String type,
                                     @RequestParam(defaultValue = "5") int topK) {
        return searchService.search(q, DocumentType.from(type), topK);
    }
}

package com.jobmatch.search;

import com.jobmatch.common.model.DocumentType;
import com.jobmatch.common.model.MetadataKeys;
import com.jobmatch.search.dto.SearchResult;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.ai.vectorstore.filter.FilterExpressionBuilder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SearchService {

    private final VectorStore vectorStore;

    public SearchService(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    public List<SearchResult> search(String query, DocumentType type, int topK) {
        var filter = new FilterExpressionBuilder()
                .eq(MetadataKeys.TYPE, type.name())
                .build();

        var request = SearchRequest.builder()
                .query(query)
                .topK(topK)
                .filterExpression(filter)
                .build();

        return vectorStore.similaritySearch(request).stream()
                .map(d -> new SearchResult(d.getText(), d.getMetadata(), d.getScore()))
                .toList();
    }
}

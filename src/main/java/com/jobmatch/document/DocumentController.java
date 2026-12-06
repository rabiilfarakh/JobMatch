package com.jobmatch.document;

import com.jobmatch.common.model.DocumentType;
import com.jobmatch.document.dto.UploadResponse;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/documents")
public class DocumentController {

    private final IngestionService ingestionService;

    public DocumentController(IngestionService ingestionService) {
        this.ingestionService = ingestionService;
    }

    @PostMapping
    public UploadResponse upload(@RequestParam MultipartFile file,
                                 @RequestParam String type) {
        return ingestionService.ingest(file, DocumentType.from(type));
    }
}

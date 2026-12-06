package com.jobmatch.document;

import com.jobmatch.common.model.DocumentType;
import com.jobmatch.common.model.MetadataKeys;
import com.jobmatch.document.dto.UploadResponse;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.tika.TikaDocumentReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.UUID;

@Service
public class IngestionService {

    private final VectorStore vectorStore;

    public IngestionService(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    public UploadResponse ingest(MultipartFile file, DocumentType type) {
        if (file.isEmpty()) {
            throw new IllegalArgumentException("Le fichier est vide");
        }

        String sourceId = UUID.randomUUID().toString();

        List<Document> docs = new TikaDocumentReader(file.getResource()).get();
        List<Document> chunks = new TokenTextSplitter().apply(docs);

        if (chunks.isEmpty()) {
            throw new IllegalStateException("Aucun texte extrait du document");
        }

        chunks.forEach(c -> {
            c.getMetadata().put(MetadataKeys.TYPE, type.name());
            c.getMetadata().put(MetadataKeys.SOURCE_ID, sourceId);
            c.getMetadata().put(MetadataKeys.FILENAME, file.getOriginalFilename());
        });

        vectorStore.add(chunks);
        return new UploadResponse(sourceId, file.getOriginalFilename(), type, chunks.size());
    }
}
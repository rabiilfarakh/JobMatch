package com.jobmatch.document.dto;

import com.jobmatch.common.model.DocumentType;

public record UploadResponse(String sourceId, String filename, DocumentType type, int chunks) {}

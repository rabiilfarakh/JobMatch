package com.jobmatch.common.model;

public enum DocumentType {
    CV, OFFER;

    public static DocumentType from(String value) {
        return valueOf(value.trim().toUpperCase());
    }
}

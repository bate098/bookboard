package com.bucketobate.bookboard.dto;

public record WorkRequest(String title, String authorName, String geoTypeName, String workTypeName,
                          String difficultyName, String pubLanguageName) {
}

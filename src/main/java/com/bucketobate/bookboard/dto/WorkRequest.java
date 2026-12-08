package com.bucketobate.bookboard.dto;

import java.util.List;

public record WorkRequest(String title, List<String> authorNames, String geoTypeName, String workTypeName,
                          String difficultyName, String pubLanguageName) {
}

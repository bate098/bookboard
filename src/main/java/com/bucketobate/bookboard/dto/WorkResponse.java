package com.bucketobate.bookboard.dto;

import com.bucketobate.bookboard.model.Author;
import com.bucketobate.bookboard.model.Work;

import java.util.List;

/**
 * What the API returns for a work. Built from a {@link Work} entity so that
 * Hibernate proxies and lazy collections never reach Jackson.
 */
public record WorkResponse(Long id, String title, List<String> authorNames, String geoTypeName,
                           String workTypeName, String difficultyName, String pubLanguageName) {

    // Must be called while the Hibernate session is open, since it reads lazy relationships
    public static WorkResponse from(Work work) {
        return new WorkResponse(
                work.getId(),
                work.getTitle(),
                work.getAuthors().stream().map(Author::getName).toList(),
                work.getGeoType().getName(),
                work.getWorkType().getName(),
                work.getDifficulty().getName(),
                work.getPubLanguage().getName()
        );
    }
}

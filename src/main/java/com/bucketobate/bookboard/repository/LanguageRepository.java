package com.bucketobate.bookboard.repository;

import com.bucketobate.bookboard.model.Language;
import org.springframework.data.repository.Repository;

import java.util.List;
import java.util.Optional;


public interface LanguageRepository extends Repository<Language, String> {
    Optional<Language> findByName(String name);

    List<Language> findAllByOrderByNameAsc();
}

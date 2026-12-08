package com.bucketobate.bookboard.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.bucketobate.bookboard.model.Work;

public interface WorkRepository extends JpaRepository<Work, Long> {

    List<Work> findByGeoTypeName(String geoType);

    List<Work> findByWorkTypeName(String workType);

    List<Work> findByAuthorName(String author);

    List<Work> findByDifficultyName(String difficulty);

    List<Work> findByPubLanguageName(String pubLanguage);
}

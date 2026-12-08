package com.bucketobate.bookboard.repository;

import com.bucketobate.bookboard.model.Difficulty;
import org.springframework.data.repository.Repository;

import java.util.List;
import java.util.Optional;


public interface DifficultyRepository extends Repository<Difficulty, String> {
    Optional<Difficulty> findByName(String name);

    // No ORDER BY: difficulties have a ranking that isn't alphabetical, so this
    // returns them in table order (in practice, the order V2 inserted them)
    List<Difficulty> findAll();
}

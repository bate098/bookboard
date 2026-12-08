package com.bucketobate.bookboard.repository;

import com.bucketobate.bookboard.model.Difficulty;
import org.springframework.data.repository.Repository;

import java.util.Optional;


public interface DifficultyRepository extends Repository<Difficulty, String> {
    Optional<Difficulty> findByName(String name);
}

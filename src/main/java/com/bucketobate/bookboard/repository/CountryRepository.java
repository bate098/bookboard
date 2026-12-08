package com.bucketobate.bookboard.repository;

import com.bucketobate.bookboard.model.Country;
import org.springframework.data.repository.Repository;

import java.util.List;
import java.util.Optional;

public interface CountryRepository extends Repository<Country, Long> {
    Optional<Country> findByName(String name);
    Optional<Country> findByIsoCode(String isoCode);
    List<Country> findAll();
}

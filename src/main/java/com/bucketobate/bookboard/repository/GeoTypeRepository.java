package com.bucketobate.bookboard.repository;

import com.bucketobate.bookboard.model.GeoType;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GeoTypeRepository extends JpaRepository<GeoType, String> {
}
package com.bucketobate.bookboard.controller;

import com.bucketobate.bookboard.model.Author;
import com.bucketobate.bookboard.model.Difficulty;
import com.bucketobate.bookboard.model.GeoType;
import com.bucketobate.bookboard.model.Language;
import com.bucketobate.bookboard.model.WorkType;
import com.bucketobate.bookboard.repository.AuthorRepository;
import com.bucketobate.bookboard.repository.DifficultyRepository;
import com.bucketobate.bookboard.repository.GeoTypeRepository;
import com.bucketobate.bookboard.repository.LanguageRepository;
import com.bucketobate.bookboard.repository.WorkTypeRepository;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Supplies the allowed values for the work form's dropdowns and author suggestions.
 */
@RestController
@RequestMapping("/api/metadata")
public class MetadataController {

    public record WorkFormOptions(List<String> authors, List<String> geoTypes, List<String> workTypes,
                                  List<String> difficulties, List<String> languages) {}

    private static final Sort BY_NAME = Sort.by("name");

    private final AuthorRepository authorRepository;
    private final GeoTypeRepository geoTypeRepository;
    private final WorkTypeRepository workTypeRepository;
    private final DifficultyRepository difficultyRepository;
    private final LanguageRepository languageRepository;

    public MetadataController(AuthorRepository a, GeoTypeRepository g, WorkTypeRepository wt,
                              DifficultyRepository d, LanguageRepository l) {
        this.authorRepository = a;
        this.geoTypeRepository = g;
        this.workTypeRepository = wt;
        this.difficultyRepository = d;
        this.languageRepository = l;
    }

    @GetMapping
    public WorkFormOptions getWorkFormOptions() {
        return new WorkFormOptions(
                authorRepository.findAll(BY_NAME).stream().map(Author::getName).toList(),
                geoTypeRepository.findAll(BY_NAME).stream().map(GeoType::getName).toList(),
                workTypeRepository.findAll(BY_NAME).stream().map(WorkType::getName).toList(),
                difficultyRepository.findAll().stream().map(Difficulty::getName).toList(),
                languageRepository.findAllByOrderByNameAsc().stream().map(Language::getName).toList()
        );
    }
}

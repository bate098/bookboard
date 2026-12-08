package com.bucketobate.bookboard.service;

import com.bucketobate.bookboard.model.Author;
import com.bucketobate.bookboard.model.Difficulty;
import com.bucketobate.bookboard.model.GeoType;
import com.bucketobate.bookboard.dto.WorkRequest;
import com.bucketobate.bookboard.model.Language;
import com.bucketobate.bookboard.model.Work;
import com.bucketobate.bookboard.exception.WorkNotFoundException;
import com.bucketobate.bookboard.model.WorkType;
import com.bucketobate.bookboard.repository.AuthorRepository;
import com.bucketobate.bookboard.repository.CountryRepository;
import com.bucketobate.bookboard.repository.DifficultyRepository;
import com.bucketobate.bookboard.repository.GeoTypeRepository;
import com.bucketobate.bookboard.repository.LanguageRepository;
import com.bucketobate.bookboard.repository.WorkRepository;
import com.bucketobate.bookboard.repository.WorkTypeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;

@Service
public class WorkService {

    private final WorkRepository workRepository;
    private final AuthorRepository authorRepository;
    private final GeoTypeRepository geoTypeRepository;
    private final WorkTypeRepository workTypeRepository;
    private final CountryRepository countryRepository;
    private final DifficultyRepository difficultyRepository;
    private final LanguageRepository languageRepository;


    /*
    private final List<Book> books = new ArrayList<>(
            List.of(
                    new Book(1L, "The Blithedale Romance", "Nathaniel Hawthorne"),
                    new Book(2L, "The Marble Faun", "Nathaniel Hawthorne")
            )
    );
    */

    public WorkService(WorkRepository w, AuthorRepository a, GeoTypeRepository g, WorkTypeRepository wt,
                       CountryRepository c, DifficultyRepository d, LanguageRepository l) {
        this.workRepository = w;
        this.authorRepository = a;
        this.geoTypeRepository = g;
        this.workTypeRepository = wt;
        this.countryRepository = c;
        this.difficultyRepository = d;
        this.languageRepository = l;
    }

    private record ResolvedRefs(List<Author> authors, GeoType geoType, WorkType workType,
                                Difficulty difficulty, Language language) {}

    private ResolvedRefs resolveRefs(WorkRequest request) {
        List<Author> authors = resolveAuthors(request.authorNames());

        GeoType geoType = geoTypeRepository.findById(request.geoTypeName())
                .orElseThrow(() -> new IllegalArgumentException("Unknown geo type: " + request.geoTypeName()));

        WorkType workType = workTypeRepository.findById(request.workTypeName())
                .orElseThrow(() -> new IllegalArgumentException("Unknown work type: " + request.workTypeName()));

        Difficulty difficulty = difficultyRepository.findByName(request.difficultyName())
                .orElseThrow(() -> new IllegalArgumentException("Unknown difficulty: " + request.difficultyName()));

        Language pubLanguage = languageRepository.findByName(request.pubLanguageName())
                .orElseThrow(() -> new IllegalArgumentException("Unknown pub language: " + request.pubLanguageName()));
        return new ResolvedRefs(authors, geoType, workType, difficulty, pubLanguage);
    }

    // Finds or creates each author, keeping the order given in the request
    private List<Author> resolveAuthors(List<String> authorNames) {
        if (authorNames == null || authorNames.isEmpty()) {
            throw new IllegalArgumentException("A work needs at least one author");
        }
        if (authorNames.stream().anyMatch(name -> name == null || name.isBlank())) {
            throw new IllegalArgumentException("Author names can't be blank");
        }
        if (new HashSet<>(authorNames).size() != authorNames.size()) {
            throw new IllegalArgumentException("Duplicate author in: " + authorNames);
        }

        return authorNames.stream()
                .map(name -> authorRepository.findByName(name)
                        .orElseGet(() -> authorRepository.save(new Author(name))))
                .toList();
    }

    public List<Work> findAll() {
        return workRepository.findAll();
    }

    public Work findById(Long id) {
        return workRepository.findById(id)
                .orElseThrow(() -> new WorkNotFoundException(id));
    }

    public List<Work> findByGeoTypeName(String geoType) {
        return workRepository.findByGeoTypeName(geoType);
    }

    public List<Work> findByWorkTypeName(String workType) {
        return workRepository.findByWorkTypeName(workType);
    }

    public List<Work> findByAuthorName(String author) {
        return workRepository.findDistinctByAuthorsName(author);
    }

    public List<Work> findByDifficultyName(String difficulty) {
        return workRepository.findByDifficultyName(difficulty);
    }

    public List<Work> findByPubLanguageName(String pubLanguage) {
        return workRepository.findByPubLanguageName(pubLanguage);
    }

    @Transactional
    public Work create(WorkRequest request) {
        ResolvedRefs refs = resolveRefs(request);

        return workRepository.save(new Work(request.title(), refs.authors(), refs.geoType(), refs.workType(),
                refs.difficulty(), refs.language()));
    }

    @Transactional
    public Work update(Long id, WorkRequest request) {
        ResolvedRefs refs = resolveRefs(request);

        Work work = findById(id);
        work.setTitle(request.title());
        work.setAuthors(refs.authors());
        work.setGeoType(refs.geoType());
        work.setWorkType(refs.workType());
        work.setDifficulty(refs.difficulty());
        work.setPubLanguage(refs.language());
        return workRepository.save(work);
    }

    public void delete(Long id) {
        if (!workRepository.existsById(id)) {
            throw new WorkNotFoundException(id);
        }
        workRepository.deleteById(id);
    }
}

package com.bucketobate.bookboard.controller;

import com.bucketobate.bookboard.dto.WorkRequest;
import com.bucketobate.bookboard.dto.WorkResponse;
import com.bucketobate.bookboard.service.WorkService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class WorkController {

    private final WorkService workService;

    public WorkController(WorkService workService) {
        this.workService = workService;
    }

    @GetMapping
    public List<WorkResponse> getAll() {
        return workService.findAll().stream().map(WorkResponse::from).toList();
    }

    @GetMapping("/{id}")
    public WorkResponse getById(@PathVariable Long id) {
        return WorkResponse.from(workService.findById(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public WorkResponse create(@RequestBody WorkRequest request) {
        return WorkResponse.from(workService.create(request));
    }

    @PutMapping("/{id}")
    public WorkResponse update(@PathVariable Long id, @RequestBody WorkRequest request) {
        return WorkResponse.from(workService.update(id, request));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        workService.delete(id);
    }

}

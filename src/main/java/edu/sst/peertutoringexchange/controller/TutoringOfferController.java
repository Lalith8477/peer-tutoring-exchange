package edu.sst.peertutoringexchange.controller;

import edu.sst.peertutoringexchange.dto.*;
import edu.sst.peertutoringexchange.service.TutoringOfferService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/listings")
public class TutoringOfferController {

    private final TutoringOfferService service;

    public TutoringOfferController(TutoringOfferService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<TutoringOfferResponse> create(
            @Valid @RequestBody TutoringOfferCreateRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.create(request));
    }

    @GetMapping
    public ResponseEntity<List<TutoringOfferResponse>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TutoringOfferResponse> findById(
            @PathVariable Long id) {

        return ResponseEntity.ok(service.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TutoringOfferResponse> replace(
            @PathVariable Long id,
            @Valid @RequestBody TutoringOfferReplaceRequest request) {

        return ResponseEntity.ok(service.replace(id, request));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<TutoringOfferResponse> patch(
            @PathVariable Long id,
            @Valid @RequestBody TutoringOfferPatchRequest request) {

        return ResponseEntity.ok(service.patch(id, request));
    }

    @GetMapping("/search")
    public ResponseEntity<List<TutoringOfferResponse>> searchByTag(
            @RequestParam String tag) {

        return ResponseEntity.ok(service.searchByTag(tag));
    }

    @GetMapping("/by-owner/{ownerId}")
    public ResponseEntity<List<TutoringOfferResponse>> findByOwnerId(
            @PathVariable Long ownerId) {

        return ResponseEntity.ok(service.findByOwnerId(ownerId));
    }
}
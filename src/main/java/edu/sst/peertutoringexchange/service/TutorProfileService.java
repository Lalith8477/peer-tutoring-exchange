package edu.sst.peertutoringexchange.service;

import edu.sst.peertutoringexchange.dto.*;
import edu.sst.peertutoringexchange.entity.TutorProfile;
import edu.sst.peertutoringexchange.repository.TutorProfileRepository;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Set;

@Service
public class TutorProfileService {

    private final TutorProfileRepository repository;

    public TutorProfileService(TutorProfileRepository repository) {
        this.repository = repository;
    }

    private TutorProfile getProfile(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Tutor profile not found"));
    }

    private void checkEmail(String email, Long currentId) {
        repository.findByEmailIgnoreCase(email).ifPresent(existing -> {
            if (!existing.getId().equals(currentId)) {
                throw new ResponseStatusException(
                        HttpStatus.CONFLICT,
                        "Email address already exists");
            }
        });
    }

    private TutorProfileResponse toResponse(TutorProfile profile) {
        return new TutorProfileResponse(
                profile.getId(),
                profile.getName(),
                profile.getEmail(),
                profile.getBio(),
                Set.copyOf(profile.getSubjectTags())
        );
    }

    private TutorProfile saveProfile(TutorProfile profile) {
        try {
            return repository.saveAndFlush(profile);
        } catch (DataIntegrityViolationException exception) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Email address already exists");
        }
    }

    @Transactional
    public TutorProfileResponse create(TutorProfileCreateRequest request) {

        checkEmail(request.email(), null);

        TutorProfile profile = new TutorProfile(
                request.name(),
                request.email(),
                request.bio(),
                request.subjectTags()
        );

        return toResponse(saveProfile(profile));
    }

    @Transactional(readOnly = true)
    public List<TutorProfileResponse> findAll() {
        return repository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public TutorProfileResponse findById(Long id) {
        return toResponse(getProfile(id));
    }

    @Transactional
    public TutorProfileResponse replace(
            Long id, TutorProfileReplaceRequest request) {

        TutorProfile profile = getProfile(id);

        checkEmail(request.email(), id);

        profile.update(
                request.name(),
                request.email(),
                request.bio(),
                request.subjectTags()
        );

        return toResponse(saveProfile(profile));
    }

    @Transactional
    public TutorProfileResponse patch(
            Long id, TutorProfilePatchRequest request) {

        TutorProfile profile = getProfile(id);

        if (request.email() != null) {
            checkEmail(request.email(), id);
            profile.updateEmail(request.email());
        }

        if (request.name() != null) {
            profile.updateName(request.name());
        }

        if (request.bio() != null) {
            profile.updateBio(request.bio());
        }

        if (request.subjectTags() != null) {
            profile.updateSubjectTags(request.subjectTags());
        }

        return toResponse(saveProfile(profile));
    }

    @Transactional(readOnly = true)
    public List<TutorProfileResponse> searchByTag(String tag) {

        if (tag == null || tag.isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Tag cannot be empty");
        }

        return repository.findDistinctByTag(tag.trim())
                .stream()
                .map(this::toResponse)
                .toList();
    }
}
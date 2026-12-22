package edu.sst.peertutoringexchange.service;

import edu.sst.peertutoringexchange.dto.*;
import edu.sst.peertutoringexchange.entity.TutorProfile;
import edu.sst.peertutoringexchange.entity.TutoringOffer;
import edu.sst.peertutoringexchange.repository.TutorProfileRepository;
import edu.sst.peertutoringexchange.repository.TutoringOfferRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Set;

@Service
public class TutoringOfferService {

    private final TutoringOfferRepository offerRepository;
    private final TutorProfileRepository profileRepository;

    public TutoringOfferService(
            TutoringOfferRepository offerRepository,
            TutorProfileRepository profileRepository) {

        this.offerRepository = offerRepository;
        this.profileRepository = profileRepository;
    }

    private TutoringOffer getOffer(Long id) {
        return offerRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Tutoring offer not found"));
    }

    private TutorProfile getOwner(Long ownerId) {
        return profileRepository.findById(ownerId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Tutor profile not found"));
    }

    private TutoringOfferResponse toResponse(TutoringOffer offer) {
        return new TutoringOfferResponse(
                offer.getId(),
                offer.getTitle(),
                offer.getDescription(),
                offer.getLearnerLevel(),
                Set.copyOf(offer.getTopicTags()),
                offer.getOwner().getId(),
                offer.getOwner().getName()
        );
    }

    @Transactional
    public TutoringOfferResponse create(
            TutoringOfferCreateRequest request) {

        TutorProfile owner = getOwner(request.ownerId());

        TutoringOffer offer = new TutoringOffer(
                request.title(),
                request.description(),
                request.learnerLevel(),
                request.topicTags(),
                owner
        );

        return toResponse(offerRepository.save(offer));
    }

    @Transactional(readOnly = true)
    public List<TutoringOfferResponse> findAll() {
        return offerRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public TutoringOfferResponse findById(Long id) {
        return toResponse(getOffer(id));
    }

    @Transactional
    public TutoringOfferResponse replace(
            Long id, TutoringOfferReplaceRequest request) {

        TutoringOffer offer = getOffer(id);
        TutorProfile owner = getOwner(request.ownerId());

        offer.update(
                request.title(),
                request.description(),
                request.learnerLevel(),
                request.topicTags(),
                owner
        );

        return toResponse(offerRepository.save(offer));
    }

    @Transactional
    public TutoringOfferResponse patch(
            Long id, TutoringOfferPatchRequest request) {

        TutoringOffer offer = getOffer(id);

        if (request.title() != null) {
            offer.updateTitle(request.title());
        }

        if (request.description() != null) {
            offer.updateDescription(request.description());
        }

        if (request.learnerLevel() != null) {
            offer.updateLearnerLevel(request.learnerLevel());
        }

        if (request.topicTags() != null) {
            offer.updateTopicTags(request.topicTags());
        }

        if (request.ownerId() != null) {
            offer.updateOwner(getOwner(request.ownerId()));
        }

        return toResponse(offerRepository.save(offer));
    }

    @Transactional(readOnly = true)
    public List<TutoringOfferResponse> searchByTag(String tag) {

        if (tag == null || tag.isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Tag cannot be empty");
        }

        return offerRepository.findDistinctByTag(tag.trim())
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<TutoringOfferResponse> findByOwnerId(Long ownerId) {

        // Check whether the tutor exists first.
        getOwner(ownerId);

        return offerRepository.findByOwner_Id(ownerId)
                .stream()
                .map(this::toResponse)
                .toList();
    }
}
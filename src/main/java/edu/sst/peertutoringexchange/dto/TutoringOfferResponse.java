package edu.sst.peertutoringexchange.dto;

import java.util.Set;

public record TutoringOfferResponse(
        Long id,
        String title,
        String description,
        String learnerLevel,
        Set<String> topicTags,
        Long ownerId,
        String ownerName
) {
}
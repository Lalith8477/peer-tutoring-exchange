package edu.sst.peertutoringexchange.dto;

import jakarta.validation.constraints.*;
import java.util.Set;

public record TutoringOfferPatchRequest(

        @Size(max = 150)
        @Pattern(regexp = ".*\\S.*")
        String title,

        @Size(max = 1000)
        @Pattern(regexp = ".*\\S.*")
        String description,

        @Size(max = 100)
        @Pattern(regexp = ".*\\S.*")
        String learnerLevel,

        Set<@NotBlank String> topicTags,

        @Positive
        Long ownerId

) {
}
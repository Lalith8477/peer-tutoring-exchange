package edu.sst.peertutoringexchange.dto;

import jakarta.validation.constraints.*;
import java.util.Set;

public record TutoringOfferReplaceRequest(

        @NotBlank
        @Size(max = 150)
        String title,

        @NotBlank
        @Size(max = 1000)
        String description,

        @NotBlank
        @Size(max = 100)
        String learnerLevel,

        @NotEmpty
        Set<@NotBlank String> topicTags,

        @NotNull
        @Positive
        Long ownerId

) {
}
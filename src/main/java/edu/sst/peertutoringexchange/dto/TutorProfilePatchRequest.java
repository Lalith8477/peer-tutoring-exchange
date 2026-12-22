package edu.sst.peertutoringexchange.dto;

import jakarta.validation.constraints.*;
import java.util.Set;

public record TutorProfilePatchRequest(

        @Size(max = 100)
        @Pattern(regexp = ".*\\S.*")
        String name,

        @Email
        @Size(max = 255)
        String email,

        @Size(max = 1000)
        @Pattern(regexp = ".*\\S.*")
        String bio,

        Set<@NotBlank String> subjectTags

) {
}
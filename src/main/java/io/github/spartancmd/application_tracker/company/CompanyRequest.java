package io.github.spartancmd.application_tracker.company;

import jakarta.validation.constraints.NotBlank;

// DTO
public record CompanyRequest(
        @NotBlank(message = "Name should not be empty.") String name,
        String street,
        String houseNumber,
        String postalCode,
        String city,
        String phoneNumber,
        String website) {
}

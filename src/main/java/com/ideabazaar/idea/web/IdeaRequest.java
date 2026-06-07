package com.ideabazaar.idea.web;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record IdeaRequest(
		@NotBlank @Size(max = 120) String title,
		@NotBlank @Size(max = 3000) String description,
		@NotBlank @Size(max = 80) String industry,
		@NotBlank @Size(max = 80) String stage,
		@NotBlank @Size(max = 120) String ownerName,
		@NotBlank @Email @Size(max = 180) String contactEmail
) {
}

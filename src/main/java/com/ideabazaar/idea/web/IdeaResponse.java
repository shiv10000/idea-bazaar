package com.ideabazaar.idea.web;

import com.ideabazaar.idea.Idea;

import java.time.Instant;

public record IdeaResponse(
		Long id,
		String title,
		String description,
		String industry,
		String stage,
		String ownerName,
		String contactEmail,
		Instant createdAt,
		Instant updatedAt
) {

	public static IdeaResponse from(Idea idea) {
		return new IdeaResponse(
				idea.getId(),
				idea.getTitle(),
				idea.getDescription(),
				idea.getIndustry(),
				idea.getStage(),
				idea.getOwnerName(),
				idea.getContactEmail(),
				idea.getCreatedAt(),
				idea.getUpdatedAt()
		);
	}
}

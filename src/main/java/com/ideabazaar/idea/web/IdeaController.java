package com.ideabazaar.idea.web;

import com.ideabazaar.idea.IdeaService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/ideas")
public class IdeaController {

	private final IdeaService ideaService;

	public IdeaController(IdeaService ideaService) {
		this.ideaService = ideaService;
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public IdeaResponse create(@Valid @RequestBody IdeaRequest request) {
		return IdeaResponse.from(ideaService.create(request));
	}

	@GetMapping
	public List<IdeaResponse> findAll() {
		return ideaService.findAll().stream()
				.map(IdeaResponse::from)
				.toList();
	}

	@GetMapping("/{id}")
	public IdeaResponse findById(@PathVariable Long id) {
		return IdeaResponse.from(ideaService.findById(id));
	}

	@PutMapping("/{id}")
	public IdeaResponse update(@PathVariable Long id, @Valid @RequestBody IdeaRequest request) {
		return IdeaResponse.from(ideaService.update(id, request));
	}

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void delete(@PathVariable Long id) {
		ideaService.delete(id);
	}
}

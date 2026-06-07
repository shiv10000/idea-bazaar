package com.ideabazaar.idea;

import com.ideabazaar.idea.web.IdeaRequest;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class IdeaService {

	private final IdeaRepository ideaRepository;

	public IdeaService(IdeaRepository ideaRepository) {
		this.ideaRepository = ideaRepository;
	}

	public Idea create(IdeaRequest request) {
		Idea idea = new Idea();
		applyRequest(idea, request);
		return ideaRepository.save(idea);
	}

	@Transactional(readOnly = true)
	public List<Idea> findAll() {
		return ideaRepository.findAll(Sort.by(Sort.Direction.DESC, "createdAt"));
	}

	@Transactional(readOnly = true)
	public Idea findById(Long id) {
		return ideaRepository.findById(id).orElseThrow(() -> new IdeaNotFoundException(id));
	}

	public Idea update(Long id, IdeaRequest request) {
		Idea idea = findById(id);
		applyRequest(idea, request);
		return idea;
	}

	public void delete(Long id) {
		Idea idea = findById(id);
		ideaRepository.delete(idea);
	}

	private void applyRequest(Idea idea, IdeaRequest request) {
		idea.setTitle(request.title().trim());
		idea.setDescription(request.description().trim());
		idea.setIndustry(request.industry().trim());
		idea.setStage(request.stage().trim());
		idea.setOwnerName(request.ownerName().trim());
		idea.setContactEmail(request.contactEmail().trim());
	}
}

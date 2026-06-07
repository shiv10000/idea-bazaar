package com.ideabazaar.idea.web;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ideabazaar.idea.IdeaRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ActiveProfiles("test")
@SpringBootTest
@AutoConfigureMockMvc
class IdeaControllerIntegrationTests {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private ObjectMapper objectMapper;

	@Autowired
	private IdeaRepository ideaRepository;

	@BeforeEach
	void setUp() {
		ideaRepository.deleteAll();
	}

	@Test
	void createsIdea() throws Exception {
		mockMvc.perform(post("/api/ideas")
						.contentType(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(validRequest())))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.id").isNumber())
				.andExpect(jsonPath("$.title").value("AI-powered inventory assistant"))
				.andExpect(jsonPath("$.industry").value("SaaS"))
				.andExpect(jsonPath("$.stage").value("Concept"))
				.andExpect(jsonPath("$.ownerName").value("Shivam"))
				.andExpect(jsonPath("$.contactEmail").value("shivam@example.com"));
	}

	@Test
	void listsIdeasNewestFirst() throws Exception {
		createIdea("First idea");
		createIdea("Second idea");

		mockMvc.perform(get("/api/ideas"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$", hasSize(2)))
				.andExpect(jsonPath("$[0].title").value("Second idea"))
				.andExpect(jsonPath("$[1].title").value("First idea"));
	}

	@Test
	void getsIdeaById() throws Exception {
		Long id = createIdea("Marketplace for startup ideas");

		mockMvc.perform(get("/api/ideas/{id}", id))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.id").value(id))
				.andExpect(jsonPath("$.title").value("Marketplace for startup ideas"));
	}

	@Test
	void updatesIdea() throws Exception {
		Long id = createIdea("Old idea title");
		IdeaRequest updateRequest = new IdeaRequest(
				"Updated startup idea",
				"Updated description for collaborators.",
				"Marketplace",
				"MVP",
				"Shivam",
				"founder@example.com"
		);

		mockMvc.perform(put("/api/ideas/{id}", id)
						.contentType(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(updateRequest)))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.title").value("Updated startup idea"))
				.andExpect(jsonPath("$.stage").value("MVP"))
				.andExpect(jsonPath("$.contactEmail").value("founder@example.com"));
	}

	@Test
	void deletesIdea() throws Exception {
		Long id = createIdea("Idea to delete");

		mockMvc.perform(delete("/api/ideas/{id}", id))
				.andExpect(status().isNoContent());

		mockMvc.perform(get("/api/ideas/{id}", id))
				.andExpect(status().isNotFound());
	}

	@Test
	void returnsNotFoundForMissingIdea() throws Exception {
		mockMvc.perform(get("/api/ideas/{id}", 999L))
				.andExpect(status().isNotFound())
				.andExpect(jsonPath("$.title").value("Idea not found"));
	}

	@Test
	void validatesCreateRequest() throws Exception {
		IdeaRequest invalidRequest = new IdeaRequest(
				"",
				"Useful description",
				"SaaS",
				"Concept",
				"Shivam",
				"not-an-email"
		);

		mockMvc.perform(post("/api/ideas")
						.contentType(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(invalidRequest)))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.title").value("Invalid request"))
				.andExpect(jsonPath("$.errors.title").exists())
				.andExpect(jsonPath("$.errors.contactEmail").exists());
	}

	private Long createIdea(String title) throws Exception {
		String response = mockMvc.perform(post("/api/ideas")
						.contentType(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(validRequest(title))))
				.andExpect(status().isCreated())
				.andReturn()
				.getResponse()
				.getContentAsString();

		return objectMapper.readValue(response, IdeaResponse.class).id();
	}

	private IdeaRequest validRequest() {
		return validRequest("AI-powered inventory assistant");
	}

	private IdeaRequest validRequest(String title) {
		return new IdeaRequest(
				title,
				"An assistant that helps small businesses forecast stock needs.",
				"SaaS",
				"Concept",
				"Shivam",
				"shivam@example.com"
		);
	}
}

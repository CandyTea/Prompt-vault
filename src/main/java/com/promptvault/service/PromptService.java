package com.promptvault.service;

import com.promptvault.dto.DashboardStats;
import com.promptvault.dto.PromptRequest;
import com.promptvault.model.Prompt;
import com.promptvault.model.PromptStatus;
import com.promptvault.repository.PromptRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class PromptService {

    private final PromptRepository promptRepository;

    public PromptService(PromptRepository promptRepository) {
        this.promptRepository = promptRepository;
    }

    public List<Prompt> getAllPrompts(String keyword, String category, Boolean favorite) {
        return promptRepository.findByOrderByUpdatedAtDesc().stream()
                .filter(prompt -> keyword == null || keyword.isBlank() || matchesKeyword(prompt, keyword))
                .filter(prompt -> category == null || category.isBlank() || prompt.getCategory().equalsIgnoreCase(category))
                .filter(prompt -> favorite == null || prompt.getFavorite().equals(favorite))
                .toList();
    }

    public Prompt getPrompt(Long id) {
        return promptRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("未找到对应 Prompt，ID: " + id));
    }

    public Prompt createPrompt(PromptRequest request) {
        Prompt prompt = new Prompt();
        mapRequestToPrompt(request, prompt);
        return promptRepository.save(prompt);
    }

    public Prompt updatePrompt(Long id, PromptRequest request) {
        Prompt prompt = getPrompt(id);
        mapRequestToPrompt(request, prompt);
        return promptRepository.save(prompt);
    }

    public void deletePrompt(Long id) {
        promptRepository.deleteById(id);
    }

    public Prompt toggleFavorite(Long id) {
        Prompt prompt = getPrompt(id);
        prompt.setFavorite(!prompt.getFavorite());
        return promptRepository.save(prompt);
    }

    public Prompt increaseUseCount(Long id) {
        Prompt prompt = getPrompt(id);
        prompt.setUseCount(prompt.getUseCount() + 1);
        return promptRepository.save(prompt);
    }

    public DashboardStats getDashboardStats() {
        List<Prompt> prompts = promptRepository.findAll();
        long favoriteCount = prompts.stream().filter(Prompt::getFavorite).count();
        long activeCount = prompts.stream().filter(prompt -> prompt.getStatus() == PromptStatus.ACTIVE).count();
        long totalUseCount = prompts.stream().mapToLong(Prompt::getUseCount).sum();

        List<String> hotCategories = prompts.stream()
                .collect(Collectors.groupingBy(Prompt::getCategory, Collectors.counting()))
                .entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue(Comparator.reverseOrder()))
                .limit(4)
                .map(Map.Entry::getKey)
                .toList();

        return new DashboardStats(prompts.size(), favoriteCount, activeCount, totalUseCount, hotCategories);
    }

    private boolean matchesKeyword(Prompt prompt, String keyword) {
        String lowerKeyword = keyword.toLowerCase();
        return prompt.getTitle().toLowerCase().contains(lowerKeyword)
                || prompt.getCategory().toLowerCase().contains(lowerKeyword)
                || prompt.getSummary().toLowerCase().contains(lowerKeyword)
                || prompt.getScenario().toLowerCase().contains(lowerKeyword)
                || prompt.getContent().toLowerCase().contains(lowerKeyword)
                || (prompt.getModelSuggestion() != null && prompt.getModelSuggestion().toLowerCase().contains(lowerKeyword))
                || (prompt.getSource() != null && prompt.getSource().toLowerCase().contains(lowerKeyword))
                || (prompt.getNotes() != null && prompt.getNotes().toLowerCase().contains(lowerKeyword))
                || prompt.getTags().stream().anyMatch(tag -> tag.toLowerCase().contains(lowerKeyword));
    }

    private void mapRequestToPrompt(PromptRequest request, Prompt prompt) {
        prompt.setTitle(request.getTitle());
        prompt.setCategory(request.getCategory());
        prompt.setScenario(request.getScenario());
        prompt.setSummary(request.getSummary());
        prompt.setContent(request.getContent());
        prompt.setModelSuggestion(request.getModelSuggestion());
        prompt.setDifficulty(request.getDifficulty());
        prompt.setStatus(request.getStatus());
        prompt.setFavorite(Boolean.TRUE.equals(request.getFavorite()));
        prompt.setUseCount(request.getUseCount() == null ? 0 : request.getUseCount());
        prompt.setSource(request.getSource());
        prompt.setNotes(request.getNotes());
        prompt.setTags(request.getTags() == null ? new java.util.ArrayList<>() : request.getTags().stream()
                .filter(tag -> tag != null && !tag.isBlank())
                .map(String::trim)
                .distinct()
                .collect(java.util.stream.Collectors.toCollection(java.util.ArrayList::new)));
    }
}

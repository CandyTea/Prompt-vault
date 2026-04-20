package com.promptvault.controller;

import com.promptvault.dto.DashboardStats;
import com.promptvault.dto.PromptRequest;
import com.promptvault.model.Prompt;
import com.promptvault.service.PromptService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/prompts")
public class PromptController {

    private final PromptService promptService;

    public PromptController(PromptService promptService) {
        this.promptService = promptService;
    }

    @GetMapping
    public List<Prompt> getAllPrompts(@RequestParam(required = false) String keyword,
                                      @RequestParam(required = false) String category,
                                      @RequestParam(required = false) Boolean favorite) {
        return promptService.getAllPrompts(keyword, category, favorite);
    }

    @GetMapping("/{id}")
    public Prompt getPrompt(@PathVariable Long id) {
        return promptService.getPrompt(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Prompt createPrompt(@Valid @RequestBody PromptRequest request) {
        return promptService.createPrompt(request);
    }

    @PutMapping("/{id}")
    public Prompt updatePrompt(@PathVariable Long id, @Valid @RequestBody PromptRequest request) {
        return promptService.updatePrompt(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletePrompt(@PathVariable Long id) {
        promptService.deletePrompt(id);
    }

    @PatchMapping("/{id}/favorite")
    public Prompt toggleFavorite(@PathVariable Long id) {
        return promptService.toggleFavorite(id);
    }

    @PatchMapping("/{id}/use")
    public Prompt increaseUseCount(@PathVariable Long id) {
        return promptService.increaseUseCount(id);
    }

    @GetMapping("/dashboard/stats")
    public DashboardStats getDashboardStats() {
        return promptService.getDashboardStats();
    }

    @GetMapping("/meta/categories")
    public List<String> getCategories() {
        return promptService.getAllPrompts(null, null, null).stream()
                .map(Prompt::getCategory)
                .distinct()
                .toList();
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "ok", "message", "Prompt Vault API 运行正常");
    }
}

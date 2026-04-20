package com.promptvault.dto;

import com.promptvault.model.PromptDifficulty;
import com.promptvault.model.PromptStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.ArrayList;
import java.util.List;

public class PromptRequest {

    @NotBlank(message = "标题不能为空")
    @Size(max = 120, message = "标题最多 120 个字符")
    private String title;

    @NotBlank(message = "分类不能为空")
    @Size(max = 80, message = "分类最多 80 个字符")
    private String category;

    @NotBlank(message = "使用场景不能为空")
    @Size(max = 80, message = "使用场景最多 80 个字符")
    private String scenario;

    @NotBlank(message = "摘要不能为空")
    @Size(max = 300, message = "摘要最多 300 个字符")
    private String summary;

    @NotBlank(message = "Prompt 内容不能为空")
    private String content;

    @Size(max = 120, message = "模型建议最多 120 个字符")
    private String modelSuggestion;

    @NotNull(message = "难度不能为空")
    private PromptDifficulty difficulty;

    @NotNull(message = "状态不能为空")
    private PromptStatus status;

    private Boolean favorite;

    private Integer useCount;

    @Size(max = 120, message = "来源最多 120 个字符")
    private String source;

    @Size(max = 400, message = "备注最多 400 个字符")
    private String notes;

    private List<String> tags = new ArrayList<>();

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getScenario() {
        return scenario;
    }

    public void setScenario(String scenario) {
        this.scenario = scenario;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getModelSuggestion() {
        return modelSuggestion;
    }

    public void setModelSuggestion(String modelSuggestion) {
        this.modelSuggestion = modelSuggestion;
    }

    public PromptDifficulty getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(PromptDifficulty difficulty) {
        this.difficulty = difficulty;
    }

    public PromptStatus getStatus() {
        return status;
    }

    public void setStatus(PromptStatus status) {
        this.status = status;
    }

    public Boolean getFavorite() {
        return favorite;
    }

    public void setFavorite(Boolean favorite) {
        this.favorite = favorite;
    }

    public Integer getUseCount() {
        return useCount;
    }

    public void setUseCount(Integer useCount) {
        this.useCount = useCount;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public List<String> getTags() {
        return tags;
    }

    public void setTags(List<String> tags) {
        this.tags = tags;
    }
}

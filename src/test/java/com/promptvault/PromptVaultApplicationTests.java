package com.promptvault;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.promptvault.dto.PromptRequest;
import com.promptvault.model.PromptDifficulty;
import com.promptvault.model.PromptStatus;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class PromptVaultApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void shouldReturnHealthStatus() throws Exception {
        mockMvc.perform(get("/api/prompts/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("ok"));
    }

    @Test
    void shouldCreateAndUpdatePrompt() throws Exception {
        PromptRequest request = buildRequest("测试 Prompt", "测试分类");

        String response = mockMvc.perform(post("/api/prompts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.title").value("测试 Prompt"))
                .andReturn()
                .getResponse()
                .getContentAsString();

        Long id = objectMapper.readTree(response).get("id").asLong();

        PromptRequest updateRequest = buildRequest("已更新 Prompt", "更新分类");
        updateRequest.setTags(java.util.List.of("updated", "tag"));

        mockMvc.perform(put("/api/prompts/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updateRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("已更新 Prompt"))
                .andExpect(jsonPath("$.category").value("更新分类"))
                .andExpect(jsonPath("$.tags[0]").value("updated"));
    }

    @Test
    void shouldRejectInvalidPromptRequest() throws Exception {
        PromptRequest request = buildRequest("", "");
        request.setScenario("");
        request.setSummary("");
        request.setContent("");
        request.setDifficulty(null);
        request.setStatus(null);

        mockMvc.perform(post("/api/prompts")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("请求参数校验失败"));
    }

    private PromptRequest buildRequest(String title, String category) {
        PromptRequest request = new PromptRequest();
        request.setTitle(title);
        request.setCategory(category);
        request.setScenario("测试场景");
        request.setSummary("测试摘要");
        request.setContent("测试内容 {{topic}}");
        request.setModelSuggestion("GPT-4o");
        request.setDifficulty(PromptDifficulty.BEGINNER);
        request.setStatus(PromptStatus.ACTIVE);
        request.setFavorite(false);
        request.setUseCount(0);
        request.setSource("测试来源");
        request.setNotes("测试备注");
        request.setTags(java.util.List.of("test", "demo"));
        return request;
    }
}

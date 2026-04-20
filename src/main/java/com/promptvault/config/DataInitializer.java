package com.promptvault.config;

import com.promptvault.dto.PromptRequest;
import com.promptvault.model.PromptDifficulty;
import com.promptvault.model.PromptStatus;
import com.promptvault.service.PromptService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner loadDemoData(PromptService promptService) {
        return args -> {
            if (!promptService.getAllPrompts(null, null, null).isEmpty()) {
                return;
            }

            promptService.createPrompt(buildPrompt(
                    "论文摘要润色助手",
                    "学术写作",
                    "毕业论文",
                    "帮助学生快速优化论文摘要逻辑、语法与学术表达。",
                    "你现在是一名高校论文指导老师，请对我提供的论文摘要进行学术化润色。要求：1. 保留原意；2. 提升逻辑性与专业表达；3. 输出修改后版本与修改说明；4. 如有必要指出研究目标、方法、结论是否完整。\n\n原始摘要：{{text}}",
                    "ChatGPT / 通义千问",
                    PromptDifficulty.INTERMEDIATE,
                    PromptStatus.ACTIVE,
                    true,
                    18,
                    "自研",
                    "适合毕业设计论文初稿阶段使用",
                    List.of("论文", "润色", "学术", "毕业设计")
            ));

            promptService.createPrompt(buildPrompt(
                    "电商详情页文案生成器",
                    "市场营销",
                    "商品运营",
                    "根据产品卖点自动生成电商详情页文案结构。",
                    "请你扮演资深电商运营策划，为以下商品生成一套详情页文案。要求包含：标题、三条核心卖点、适合人群、使用场景、促销氛围语、结尾行动号召。整体风格偏向年轻化、转化导向。\n\n商品信息：{{product_info}}",
                    "Claude / GPT-4",
                    PromptDifficulty.BEGINNER,
                    PromptStatus.ACTIVE,
                    false,
                    25,
                    "课程实践",
                    "适合新媒体运营课程项目展示",
                    List.of("电商", "文案", "运营", "营销")
            ));

            promptService.createPrompt(buildPrompt(
                    "会议纪要结构化整理",
                    "办公提效",
                    "团队协作",
                    "将零散会议记录整理成清晰的任务纪要。",
                    "请把下面的会议记录整理为正式会议纪要，输出格式包括：会议主题、参会人员、核心结论、待办事项、负责人、截止时间、风险提醒。如信息缺失请标注“待补充”。\n\n会议记录：{{meeting_notes}}",
                    "DeepSeek / GPT-4o",
                    PromptDifficulty.BEGINNER,
                    PromptStatus.ACTIVE,
                    true,
                    31,
                    "企业办公",
                    "适合课程答辩时演示 AI 在办公场景中的实际价值",
                    List.of("会议纪要", "办公", "总结", "效率")
            ));

            promptService.createPrompt(buildPrompt(
                    "短视频脚本分镜设计",
                    "内容创作",
                    "短视频策划",
                    "帮助内容创作者快速完成 60 秒短视频脚本结构。",
                    "你是一名短视频导演，请围绕主题生成一个 60 秒短视频脚本。要求包含：开场钩子、镜头分段、台词、字幕提示、音乐建议、结尾互动话术。整体节奏紧凑，适合抖音/快手平台传播。\n\n主题：{{topic}}",
                    "Kimi / GPT-4o",
                    PromptDifficulty.ADVANCED,
                    PromptStatus.ACTIVE,
                    false,
                    12,
                    "项目采集",
                    "可作为新媒体方向毕业作业示例",
                    List.of("短视频", "脚本", "内容创作", "分镜")
            ));
        };
    }

    private PromptRequest buildPrompt(String title,
                                      String category,
                                      String scenario,
                                      String summary,
                                      String content,
                                      String modelSuggestion,
                                      PromptDifficulty difficulty,
                                      PromptStatus status,
                                      boolean favorite,
                                      int useCount,
                                      String source,
                                      String notes,
                                      List<String> tags) {
        PromptRequest request = new PromptRequest();
        request.setTitle(title);
        request.setCategory(category);
        request.setScenario(scenario);
        request.setSummary(summary);
        request.setContent(content);
        request.setModelSuggestion(modelSuggestion);
        request.setDifficulty(difficulty);
        request.setStatus(status);
        request.setFavorite(favorite);
        request.setUseCount(useCount);
        request.setSource(source);
        request.setNotes(notes);
        request.setTags(tags);
        return request;
    }
}

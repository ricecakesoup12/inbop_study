package com.inboproject.projectstudy.common.service;

import com.inboproject.projectstudy.common.dto.PersonRequest;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@Service
public class AiProxyService {

    private final RestTemplate openAiRestTemplate;

    public AiProxyService(@Qualifier("openAiRestTemplate") RestTemplate openAiRestTemplate) {
        this.openAiRestTemplate = openAiRestTemplate;
    }

    public ResponseEntity<?> callOpenAiAndReturn(PersonRequest request) {
        // 1) OpenAI 요청 바디 구성 (Chat Completions 예시)
        Map<String, Object> body = new HashMap<>();
        body.put("model", "gpt-4o-mini");

        Map<String, Object> person = request.getPerson(); // {name, gender, age}
        String prompt = String.format("이름:%s, 성별:%s, 나이:%s 를 한 문장 요약.",
                person.get("name"), person.get("gender"), person.get("age"));

        List<Map<String, Object>> messages = List.of(
                Map.of("role", "system", "content", "You are a concise assistant."),
                Map.of("role", "user", "content", prompt)
        );
        body.put("messages", messages);

        // 2) HTTP 엔티티
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(body, headers);

        try {
            ResponseEntity<Map> res = openAiRestTemplate.postForEntity(
                    "https://api.openai.com/v1/chat/completions",
                    entity,
                    Map.class
            );

            // 3) 응답 파싱: choices[0].message.content
            String summary = "";
            Map<?, ?> resBody = res.getBody();
            if (resBody != null) {
                Object choices = resBody.get("choices");
                if (choices instanceof List<?> list && !list.isEmpty()) {
                    Object first = list.get(0);
                    if (first instanceof Map<?, ?> m) {
                        Object msg = m.get("message");
                        if (msg instanceof Map<?, ?> mm) {
                            Object content = mm.get("content");
                            if (content != null) summary = content.toString();
                        }
                    }
                }
            }

            Map<String, Object> out = new HashMap<>();
            out.put("summary", summary);
            out.put("model", body.get("model"));

            return ResponseEntity.status(res.getStatusCode()).body(out);

        } catch (Exception e) {
            Map<String, Object> error = new HashMap<>();
            error.put("error", "OpenAI 호출 실패");
            error.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_GATEWAY).body(error);
        }
    }
}

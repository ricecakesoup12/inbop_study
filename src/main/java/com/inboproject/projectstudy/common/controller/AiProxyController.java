package com.inboproject.projectstudy.common.controller;

import com.inboproject.projectstudy.common.dto.PersonRequest;
import com.inboproject.projectstudy.common.service.AiProxyService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/test")
public class TestController {

    private final AiProxyService aiProxyService;

    public TestController(AiProxyService aiProxyService) {
        this.aiProxyService = aiProxyService;
    }

    @PostMapping("/data")
    public ResponseEntity<?> receiveData(@RequestBody PersonRequest request) {
        // 기존: return ResponseEntity.ok(request);
        // 변경: OpenAI 호출 결과를 반환
        return aiProxyService.callOpenAiAndReturn(request);
    }
}

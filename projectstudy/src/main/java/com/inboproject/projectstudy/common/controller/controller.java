package com.inboproject.projectstudy.common.controller;

import com.inboproject.projectstudy.common.BoardVO;
import com.inboproject.projectstudy.common.dto.PersonRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;

@RestController
@RequestMapping("/api")
public class controller {
    public controller() {
        System.out.println("controller 생성");
    }

    @GetMapping("/hello")
    public String hello(String name) {
        return "hello " + name;
    }

    @GetMapping("/getBoard")
    public BoardVO getBoard() {
        BoardVO board = new BoardVO();
        board.setSeq(1);
        board.setTitle("테스트 타이틀");
        board.setWriter("테스터");
        board.setContent("테스트...");
        board.setCreateDate(new Date());
        board.setCnt(0);
        System.out.println("board 생성");
        System.out.println(System.getenv("OPENAI_API_KEY"));
        System.out.println(board.getClass());
        return board;
    }

    @PostMapping("/test/data")
    public ResponseEntity<?> receiveData(@RequestBody PersonRequest request) {
        // 콘솔 출력
        System.out.println("=== 받은 데이터 ===");
        System.out.println("버전: " + request.getMeta().getVersion());
        System.out.println("생성시각: " + request.getMeta().getGenerated_at());
        System.out.println("로케일: " + request.getMeta().getLocale());
        System.out.println("인적사항: " + request.getPerson());

        // 그대로 응답으로 돌려주기
        return ResponseEntity.ok(request);
    }


}

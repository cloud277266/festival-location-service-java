package com.project.festivallocationservicejava.controller;

import com.project.festivallocationservicejava.service.FestivalService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController // 이 클래스가 JSON 응답을 내려주는 API 컨트롤러임을 알립니다.
@RequestMapping("/api") // 이 컨트롤러의 기본 주소는 /api로 시작합니다.
@RequiredArgsConstructor
public class FestivalController {

    private final FestivalService festivalService;

    // 🚨 핵심 포인트: 기존 PHP 파일명과 똑같은 주소로 매핑하여 프론트엔드를 속입니다(?)!
    @GetMapping("/get_festivals.php")
    public Map<String, Object> getFestivals(
            @RequestParam(defaultValue = "1") int type,
            @RequestParam(defaultValue = "37.5665") double lat,
            @RequestParam(defaultValue = "126.9780") double lng,
            @RequestParam(defaultValue = "1") int page) {

        // 파라미터를 그대로 Service로 넘겨서 결과를 반환합니다.
        return festivalService.getFestivals(type, lat, lng, page);
    }
}
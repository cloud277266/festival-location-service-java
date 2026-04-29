package com.project.festivallocationservicejava.service;

import com.project.festivallocationservicejava.repository.FestivalRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service // 이 클래스가 서비스 로직을 담당함을 알립니다.
@RequiredArgsConstructor // Lombok: final이 붙은 필드의 생성자를 자동으로 만들어줍니다. (의존성 주입)
public class FestivalService {

    private final FestivalRepository festivalRepository;

    public Map<String, Object> getFestivals(int type, double lat, double lng, int page) {
        int limit = 12; // 한 페이지당 12개씩
        // Spring의 페이지는 0부터 시작하므로 (page - 1)을 해줍니다.
        Pageable pageable = PageRequest.of(page - 1, limit);
        Page<?> resultPage;

        // Type에 따라 알맞은 Repository 메서드를 호출합니다.
        if (type == 1) {
            resultPage = festivalRepository.findNearbyFestivals(lat, lng, pageable);
        } else if (type == 2) {
            resultPage = festivalRepository.findOngoingFestivals(pageable);
        } else {
            resultPage = festivalRepository.findUpcomingFestivals(pageable);
        }

        // 기존 PHP에서 넘겨주던 JSON 구조와 100% 동일하게 Map을 구성합니다.
        Map<String, Object> response = new HashMap<>();
        response.put("status", "success");
        response.put("data", resultPage.getContent());
        response.put("total_pages", resultPage.getTotalPages()); // 전체 페이지 수 자동 계산!
        response.put("current_page", page);

        return response;
    }
}
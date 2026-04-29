package com.project.festivallocationservicejava.repository;

import java.time.LocalDate;

// DB에서 축제 정보와 '계산된 거리(distance)'를 한 번에 받아오기 위한 맞춤형 그릇입니다.
public interface FestivalProjection {
    String getContentid();
    String getTitle();
    String getAddr1();
    String getTel();
    String getFirstimage();
    Double getMapx();
    Double getMapy();
    LocalDate getEventstartdate();
    LocalDate getEventenddate();

    // 이 부분이 핵심! DB에서 하버사인 공식으로 계산한 거리값이 여기에 쏙 들어옵니다.
    Double getDistance();
}
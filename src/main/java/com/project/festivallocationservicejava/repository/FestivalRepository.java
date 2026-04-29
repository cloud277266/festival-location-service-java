package com.project.festivallocationservicejava.repository;

import com.project.festivallocationservicejava.entity.Festival;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

// JpaRepository를 상속받는 순간, 기본적은 CRUD(저장, 조회, 수정, 삭제) 기능이 자동으로 생성됩니다.
public interface FestivalRepository extends JpaRepository<Festival, String> {

    // [Type 1] 내 주변 축제 (하버사인 거리순 정렬) - Native Query 사용
    @Query(value = "SELECT *, " +
            "(6371 * acos(LEAST(1.0, GREATEST(-1.0, " +
            "cos(radians(:lat)) * cos(radians(mapy)) * cos(radians(mapx) - radians(:lng)) + " +
            "sin(radians(:lat)) * sin(radians(mapy)))))) AS distance " +
            "FROM festivals " +
            "WHERE eventstartdate <= CURDATE() AND eventenddate >= CURDATE() " +
            "ORDER BY distance ASC",
            countQuery = "SELECT count(*) FROM festivals WHERE eventstartdate <= CURDATE() AND eventenddate >= CURDATE()",
            nativeQuery = true)
    Page<FestivalProjection> findNearbyFestivals(@Param("lat") double lat, @Param("lng") double lng, Pageable pageable);

    // [Type 2] 진행 중인 축제
    // 거리 계산이 필요 없으므로 순수 Java 객체를 대상으로 하는 JPQL 쿼리를 사용합니다.
    @Query("SELECT f FROM Festival f WHERE f.eventstartdate <= CURRENT_DATE AND f.eventenddate >= CURRENT_DATE ORDER BY f.eventenddate ASC")
    Page<Festival> findOngoingFestivals(Pageable pageable);

    // [Type 3] 오픈 예정 축제
    @Query("SELECT f FROM Festival f WHERE f.eventstartdate > CURRENT_DATE ORDER BY f.eventstartdate ASC")
    Page<Festival> findUpcomingFestivals(Pageable pageable);
}
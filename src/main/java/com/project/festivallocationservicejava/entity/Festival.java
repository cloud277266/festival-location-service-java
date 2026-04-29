package com.project.festivallocationservicejava.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity // 이 클래스가 데이터베이스의 테이블과 1:1로 매핑됨을 Spring에게 알립니다.
@Table(name = "festivals") // 실제 DB에 있는 테이블 이름과 연결합니다.
@Getter // Lombok: 모든 필드의 Getter(가져오기) 메서드를 자동으로 만들어줍니다.
@NoArgsConstructor
public class Festival {

    @Id // 이 필드가 테이블의 기본키(Primary Key)임을 알립니다.
    @Column(name = "contentid", length = 50)
    private String contentid;

    @Column(nullable = false) // null 값을 허용하지 않음 (필수값)
    private String title;

    private String addr1;
    private String tel;
    private String firstimage;

    private Double mapx;
    private Double mapy;

    private LocalDate eventstartdate;
    private LocalDate eventenddate;

}
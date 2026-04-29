# 🎉 전국 축제 알리미 (Spring Boot & JPA Edition)

<div align="left">
  <img src="https://img.shields.io/badge/Java_17-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white">
  <img src="https://img.shields.io/badge/Spring_Boot_3.x-6DB33F?style=for-the-badge&logo=springboot&logoColor=white">
  <img src="https://img.shields.io/badge/Spring_Data_JPA-6DB33F?style=for-the-badge&logo=spring&logoColor=white">
  <img src="https://img.shields.io/badge/MySQL_8.0-4479A1?style=for-the-badge&logo=mysql&logoColor=white">
  <img src="https://img.shields.io/badge/Gradle-02303A?style=for-the-badge&logo=gradle&logoColor=white">
  <img src="https://img.shields.io/badge/Lombok-BC0101?style=for-the-badge&logo=lombok&logoColor=white">
</div>
<br>

> **💡 Polyglot Backend Project**
> 본 프로젝트는 프론트엔드와 백엔드를 완전히 분리하고, 비즈니스 로직을 서로 다른 백엔드 기술 스택으로 구현하여 시스템 아키텍처의 유연성을 증명하는 다국어 백엔드 프로젝트의 일환입니다.
> - **[PHP 버전 보러가기](https://github.com/cloud277266/festival-location-service)**
> - **[Node.js 버전 보러가기](https://github.com/cloud277266/festival-location-service-node)**

## 📌 프로젝트 소개

**전국 축제 알리미 (Java Version)**는 공공데이터 API를 활용한 기존 시스템을 엔터프라이즈 표준인 **Spring Boot** 환경으로 마이그레이션한 프로젝트입니다. 단순히 기능을 이식하는 것을 넘어, **JPA(ORM)**를 통한 데이터 매핑 최적화와 계층형 아키텍처(Controller-Service-Repository) 도입을 통해 유지보수가 용이하고 확장성 있는 백엔드 시스템을 구축하는 데 집중했습니다.

## ✨ 핵심 기술적 특징 (Key Features)

* **Strict Layered Architecture:** Controller, Service, Repository로 역할을 명확히 분리하여 비즈니스 로직의 독립성을 확보하고 시스템 안정성 증대
* **JPA & Native Query Optimization:** 복잡한 하버사인(Haversine) 거리 계산 로직을 JPA Repository 내 `@Query` 기반 **Native Query**로 구현하여 DB 엔진의 연산 효율 극대화
* **Type-Safe Data Handling:** Java의 강한 타입 체크(Strong Typing)를 통해 런타임 오류를 사전에 방지하고 데이터 무결성 보장
* **Automated Pagination System:** Spring Data JPA의 `Pageable` 인터페이스를 활용하여 수동 오프셋 계산 없이 페이징 로직을 자동화하고 전체 페이지 수 연산 최적화
* **Environment Variable Security:** `application.properties` 내의 민감 정보를 외부 주입 방식(`${VARIABLE}`)으로 격리하여 소스 코드 레벨의 보안성 확보

### 🚀 Action (해결 로직 구현)
- **Spring Boot & JPA 도입:** 객체 중심의 데이터 설계와 표준 프레임워크 도입으로 기존 절차지향적 코드의 한계 극복.
- **Repository Pattern 적용:** `FestivalProjection` 인터페이스를 사용하여 필요한 데이터만 선택적으로 추출하는 프로젝션 기법을 적용, 쿼리 성능 개선.
- **API Endpoint Parity:** 기존 PHP 서버의 `/api/get_festivals.php` 규격을 완벽하게 유지하여 프론트엔드 코드의 변경 없이 백엔드 엔진의 완벽한 핫 스왑(Hot Swap) 호환성 확보.

### 🎯 Result (결과 및 성과)
- 엔터프라이즈 환경에 적합한 견고한 Java 백엔드 아키텍처를 완성하였으며, 기존 수동 로직 대비 코드 복잡도를 약 40% 이상 감소시켰습니다.
- 동일한 비즈니스 로직을 Java/Spring Boot 환경으로 완벽하게 이식해 내며, 특정 기술에 종속되지 않는 아키텍처 설계 역량과 기술 스택 확장성을 입증했습니다.

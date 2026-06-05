# Instagram Graph API 연동 테스트

Instagram Graph API를 활용하여 인스타그램 계정 및 게시물 데이터를 조회하는 Spring Boot 테스트 프로젝트입니다.

## 기술 스택

- Java 21
- Spring Boot 3.5
- Instagram Graph API (graph.instagram.com)

## 사전 요구사항

- Meta 개발자 계정 및 앱 생성
- Instagram 비즈니스 또는 크리에이터 계정
- Meta 앱에 **"Instagram에서 메시지 및 콘텐츠 관리"** 이용 사례 추가
- Access Token 발급

> 토큰 발급 절차는 별도 메뉴얼 참고

## 설정 방법

`src/main/resources/application-local.properties` 파일을 생성하고 아래 내용을 입력하세요.

```properties
instagram.access-token=발급받은_토큰
instagram.user-id=유저ID
```

> `application-local.properties` 는 `.gitignore` 에 등록되어 있으므로 Git에 업로드되지 않습니다.

## 실행 방법

서버를 실행하면 콘솔에 자동으로 조회 결과가 출력됩니다.

```
=== Instagram Profile ===
ID: 17841426287479615
팔로워 수: 100
게시물 수: 50
도달 수: 154
========================
=== Instagram Media Insights ===
게시물 ID: 18087874160229779
게시물 유형: IMAGE
게시 시각: 2026-06-01T12:00:00+0000
게시물 도달 수: 220
게시물 조회 수: 300
게시물 저장 수: 10
게시물 공유 수: 5
게시물 좋아요 수: 30
게시물 댓글 수: 3
게시물 팔로우 수: 2
게시물 프로필 활동: 1
================================
```

## 조회 데이터

### 계정 정보
| 항목 | 설명 |
|------|------|
| 팔로워 수 | 계정 팔로워 수 |
| 게시물 수 | 전체 게시물 수 |
| 도달 수 | 도달한 고유 사용자 수 |

### 게시물 인사이트 (전체 게시물)
| 항목 | 설명 | 지원 유형 |
|------|------|-----------|
| 도달 수 | 게시물을 본 고유 사용자 수 | 전체 |
| 조회 수 | 게시물 총 조회 수 | 전체 |
| 저장 수 | 게시물 저장 수 | 전체 |
| 공유 수 | 게시물 공유 수 | 전체 |
| 좋아요 수 | 게시물 좋아요 수 | 전체 |
| 댓글 수 | 게시물 댓글 수 | 전체 |
| 팔로우 수 | 게시물을 통한 신규 팔로우 수 | IMAGE, CAROUSEL_ALBUM |
| 프로필 활동 | 게시물 참여 후 프로필에서 수행한 행동 수 | IMAGE, CAROUSEL_ALBUM |

> `IMAGE`, `CAROUSEL_ALBUM` 이외의 유형(REELS 등)은 팔로우 수, 프로필 활동이 `NONE` 으로 표시됩니다.

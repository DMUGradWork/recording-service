# Recording Query Service

기록 도메인의 조회 서비스 (출석 기록, 데이팅/스터디 참여 내역 조회)

## 🔧 환경 설정
- **포트**: 8084
- **데이터베이스**: MongoDB
- **Kafka**: localhost:9092
- **인증**: JWT (X-Owner-Id 헤더)

## 🏗️ 아키텍처
- **CQRS Query Side** (읽기 전용, 최적화된 조회)
- **Event-Driven Architecture** (Kafka Consumer)
- **MongoDB** (Document 기반 빠른 조회)
- **Materialized View** (이벤트로부터 조회 모델 구축)

## 📡 이벤트 수신

Command Service로부터 Kafka 이벤트를 수신하여 MongoDB에 저장

### 수신 토픽 & 이벤트

| 토픽 | 이벤트 | 저장 컬렉션 |
|------|--------|-------------|
| `grewmeet.recording.attendance` | AttendanceRecordCreated | attendance_records |
| `grewmeet.recording.dating-participation` | DatingParticipationRecorded | dating_participations |
| `grewmeet.recording.study-participation` | StudyParticipationRecorded | study_participations |

<details>
<summary><strong>AttendanceRecordCreated</strong></summary>

```java
public record AttendanceRecordCreated(
    Long id,
    String userId,
    LocalDateTime attendanceTime,
    LocalDateTime createdAt
) {}
```

**MongoDB Document:**
```json
{
  "_id": "123",
  "userId": "user_abc",
  "attendanceTime": "2025-01-03T10:00:00",
  "createdAt": "2025-01-03T10:00:00"
}
```

</details>

<details>
<summary><strong>DatingParticipationRecorded</strong></summary>

```java
public record DatingParticipationRecorded(
    Long id,
    UUID datingGroupId,
    UUID userId,
    UUID meetingId,
    String eventName,
    LocalDateTime scheduledAt,
    LocalDateTime meetingCreatedAt,
    LocalDateTime recordedAt
) {}
```

**MongoDB Document:**
```json
{
  "_id": "456",
  "datingGroupId": "uuid-...",
  "userId": "uuid-...",
  "meetingId": "uuid-...",
  "eventName": "커피 데이트",
  "scheduledAt": "2025-01-03T19:00:00",
  "meetingCreatedAt": "2025-01-03T18:00:00",
  "recordedAt": "2025-01-03T19:30:00"
}
```

</details>

<details>
<summary><strong>StudyParticipationRecorded</strong></summary>

```java
public record StudyParticipationRecorded(
    Long id,
    UUID studyGroupId,
    UUID userId,
    UUID meetingId,
    String studyGroupName,
    String meetingName,
    LocalDateTime completedAt,
    LocalDateTime recordedAt
) {}
```

**MongoDB Document:**
```json
{
  "_id": "789",
  "studyGroupId": "uuid-...",
  "userId": "uuid-...",
  "meetingId": "uuid-...",
  "studyGroupName": "Java 스터디",
  "meetingName": "5주차 모임",
  "completedAt": "2025-01-03T14:00:00",
  "recordedAt": "2025-01-03T14:30:00"
}
```

</details>

## 📋 API 엔드포인트

모든 API는 `X-Owner-Id` 헤더로 사용자 인증

### 출석 기록 조회
**GET** `/api/recordings/attendance`
- 응답: 사용자의 모든 출석 기록 리스트

```json
[
  {
    "id": "123",
    "userId": "user_abc",
    "attendanceTime": "2025-01-03T10:00:00",
    "createdAt": "2025-01-03T10:00:00"
  }
]
```

### 데이팅 참여 내역 조회
**GET** `/api/recordings/dating`
- 응답: 사용자의 모든 데이팅 참여 내역

```json
[
  {
    "id": "456",
    "datingGroupId": "uuid-...",
    "userId": "uuid-...",
    "meetingId": "uuid-...",
    "eventName": "커피 데이트",
    "scheduledAt": "2025-01-03T19:00:00",
    "meetingCreatedAt": "2025-01-03T18:00:00",
    "recordedAt": "2025-01-03T19:30:00"
  }
]
```

### 스터디 참여 내역 조회
**GET** `/api/recordings/study`
- 응답: 사용자의 모든 스터디 참여 내역

```json
[
  {
    "id": "789",
    "studyGroupId": "uuid-...",
    "userId": "uuid-...",
    "meetingId": "uuid-...",
    "studyGroupName": "Java 스터디",
    "meetingName": "5주차 모임",
    "completedAt": "2025-01-03T14:00:00",
    "recordedAt": "2025-01-03T14:30:00"
  }
]
```

### 전체 기록 조회
**GET** `/api/recordings`
- 응답: 사용자의 모든 기록 통합 조회

```json
{
  "attendanceRecords": [...],
  "datingParticipations": [...],
  "studyParticipations": [...]
}
```

### 출석 횟수 조회
**GET** `/api/recordings/attendance/count`
- 응답: 총 출석 횟수

```json
{
  "userId": "user_abc",
  "totalCount": 42
}
```

## 🚀 실행

### 로컬 개발
```bash
# MongoDB 필요 (Docker Compose 사용)
docker-compose up -d mongodb

# 서비스 시작
./gradlew bootRun
```

### Docker Compose로 전체 환경 실행
```bash
docker-compose up -d
```

## 📊 데이터 모델 (MongoDB Collections)

### attendance_records
```javascript
{
  _id: String,              // MongoDB ObjectId
  userId: String,           // 인덱스
  attendanceTime: DateTime,
  createdAt: DateTime
}
```

### dating_participations
```javascript
{
  _id: String,
  datingGroupId: UUID,
  userId: UUID,             // 인덱스
  meetingId: UUID,
  eventName: String,
  scheduledAt: DateTime,
  meetingCreatedAt: DateTime,
  recordedAt: DateTime
}
```

### study_participations
```javascript
{
  _id: String,
  studyGroupId: UUID,
  userId: UUID,             // 인덱스
  meetingId: UUID,
  studyGroupName: String,
  meetingName: String,
  completedAt: DateTime,
  recordedAt: DateTime
}
```

## 🛠️ 기술 스택
- **Java 21** & Spring Boot 3.5.5
- **Spring Data MongoDB**
- **Apache Kafka** Consumer
- **Lombok** 코드 간소화
- **Gradle** Build Tool

## 🔒 핵심 특징
- **읽기 전용** (쓰기 작업 없음, 이벤트로만 데이터 갱신)
- **빠른 조회** (MongoDB의 유연한 스키마)
- **Eventually Consistent** (이벤트 기반 동기화)
- **사용자 중심 인덱스** (userId로 최적화)

## 📈 Event Sourcing Flow

```
[Command Service]
    → 상태 변경 (MySQL)
    → Kafka 이벤트 발행
                ↓
        [Kafka Topics]
                ↓
    [Query Service Consumer]
    → MongoDB 저장
    → 조회 API 제공
                ↓
            [Client]
```

## ⚡ 성능 최적화
- userId 필드 인덱스 생성
- 불변 Document 모델 (final 필드)
- Stream API 활용한 효율적 변환

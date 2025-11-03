package com.grewmeet.recording.recordingqueryservice.domain;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * 데이팅 참여 기록 MongoDB Document
 */
@Getter
@RequiredArgsConstructor
@Document(collection = "dating_participations")
public class DatingParticipationDocument {

    @Id
    private final String id;                            // MongoDB ObjectId

    private final UUID datingGroupId;                   // 데이팅 그룹 ID
    @Indexed
    private final UUID userId;                          // 사용자 ID
    private final UUID meetingId;                       // 미팅 ID
    private final String eventName;                     // 이벤트명
    private final LocalDateTime scheduledAt;            // 예정 시간
    private final LocalDateTime meetingCreatedAt;       // 미팅 생성 시간
    private final LocalDateTime recordedAt;             // 기록 생성 시간
}

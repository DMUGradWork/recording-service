package com.grewmeet.recording.recordingqueryservice.domain;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * 스터디 참여 기록 MongoDB Document
 */
@Getter
@RequiredArgsConstructor
@Document(collection = "study_participations")
public class StudyParticipationDocument {

    @Id
    private final String id;                        // MongoDB ObjectId

    private final UUID studyGroupId;                // 스터디 그룹 ID
    @Indexed
    private final UUID userId;                      // 사용자 ID
    private final UUID meetingId;                   // 미팅 ID
    private final String studyGroupName;            // 스터디 그룹명
    private final String meetingName;               // 미팅명
    private final LocalDateTime completedAt;        // 완료 시간
    private final LocalDateTime recordedAt;         // 기록 생성 시간
}

package com.grewmeet.recording.recordingqueryservice.repository;

import com.grewmeet.recording.recordingqueryservice.domain.StudyParticipationDocument;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface StudyParticipationRepository extends MongoRepository<StudyParticipationDocument, String> {

    /**
     * 사용자 ID로 스터디 참여 내역 조회
     */
    List<StudyParticipationDocument> findByUserId(UUID userId);
}

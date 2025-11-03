package com.grewmeet.recording.recordingqueryservice.repository;

import com.grewmeet.recording.recordingqueryservice.domain.DatingParticipationDocument;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface DatingParticipationRepository extends MongoRepository<DatingParticipationDocument, String> {

    /**
     * 사용자 ID로 데이팅 참여 내역 조회
     */
    List<DatingParticipationDocument> findByUserId(UUID userId);
}

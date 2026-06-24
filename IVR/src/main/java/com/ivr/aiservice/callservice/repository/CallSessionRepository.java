package com.ivr.aiservice.callservice.repository;

import com.ivr.aiservice.callservice.entity.CallSession;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface CallSessionRepository extends JpaRepository<CallSession, Long> {

    Optional<CallSession> findBySessionId(UUID sessionId);

    Optional<CallSession> findByCallSid(String callSid);

}

//JpaRepository is a central interface from the Spring Data JPA library. It completely eliminates the need to write boilerplate database access code (like SQL queries, connection handling, or transaction management) for your entities.
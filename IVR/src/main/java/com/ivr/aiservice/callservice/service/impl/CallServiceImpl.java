package com.ivr.aiservice.callservice.service.impl;

import com.ivr.aiservice.callservice.dto.CallResponse;
import com.ivr.aiservice.callservice.dto.IncomingCallRequest;
import com.ivr.aiservice.callservice.dto.TwilioVoiceRequest;
import com.ivr.aiservice.callservice.entity.CallSession;
import com.ivr.aiservice.callservice.enums.CallStatus;
import com.ivr.aiservice.callservice.repository.CallSessionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class CallServiceImpl implements CallService {

    private final CallSessionRepository repository;

    @Override
    public CallResponse createSession(TwilioVoiceRequest request) {

        CallSession session =
                CallSession.builder()
                        .callSid(request.getCallSid())
                        .callerNumber(request.getFrom())
                        .receiverNumber(request.getTo())
                        .status(CallStatus.NEW)
                        .language("en")
                        .startTime(LocalDateTime.now())
                        .build();

        repository.save(session);

        return CallResponse.builder()
                .sessionId(session.getSessionId().toString())
                .message("Session Created")
                .build();

    }

}

package com.ivr.aiservice.callservice.service.impl;

import com.ivr.aiservice.callservice.dto.CallResponse;
import com.ivr.aiservice.callservice.dto.IncomingCallRequest;
import com.ivr.aiservice.callservice.dto.TwilioVoiceRequest;

public interface CallService {

    CallResponse createSession(TwilioVoiceRequest request);
}

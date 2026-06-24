package com.ivr.aiservice.callservice.dto;

import lombok.Data;

@Data
public class TwilioVoiceRequest {

    private String CallSid;

    private String From;

    private String To;

    private String CallStatus;

}

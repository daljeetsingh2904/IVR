package com.ivr.aiservice.callservice.dto;

import lombok.Data;

@Data
public class IncomingCallRequest {

    private String callSid;

    private String from;

    private String to;

}

/**
 * What is DTO?
 * A DTO is an object that carries data between processes or application layers
 *
 * Why DTO?
 * Never expose Entity. Good for security
 * Suppose tomorrow Twilio adds 15 fields.
 * Only DTO changes.
 * Entity remains stable.
 *
 * @Data
 * It is used to generate getters , setter , toString() , equals() & hashCode(),RequiredArgsConstructor
 *
 * RequiredArgsConstructor - A constructor for all fields marked as final
 */
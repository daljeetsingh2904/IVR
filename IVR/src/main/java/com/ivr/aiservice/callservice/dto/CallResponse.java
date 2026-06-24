package com.ivr.aiservice.callservice.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CallResponse {

    private String sessionId;

    private String message;

}
/**
 * @Builder Annotation
 * By using this lombok generates an inner builder class.
 * You can instantiate the methods by chaning method.
 * When using Builder annotation always use @NoArgsConstructor , @AllArgsConstructor coz it can hide the default constructor to hide
 * when trying to read incoming requests.
 */

package com.ivr.aiservice.callservice.controller;

import com.ivr.aiservice.callservice.dto.CallResponse;
import com.ivr.aiservice.callservice.dto.IncomingCallRequest;
import com.ivr.aiservice.callservice.dto.TwilioVoiceRequest;
import com.ivr.aiservice.callservice.service.impl.CallService;
import com.twilio.twiml.VoiceResponse;
import com.twilio.twiml.voice.Say;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/calls")
@RequiredArgsConstructor
public class CallController {

    private final CallService callService;

    @PostMapping(
            value = "/voice",
//            consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE,
            produces = MediaType.APPLICATION_XML_VALUE
    )
    public String receiveCall(
            @RequestParam Map<String, String> params
    ) {

        System.out.println("\n========== TWILIO REQUEST ==========");

        params.forEach((key, value) ->
                System.out.println(key + " = " + value));

        System.out.println("====================================\n");

        VoiceResponse response =
                new VoiceResponse.Builder()
                        .say(
                                new Say.Builder("Welcome to AI Banking Assistant.")
                                        .voice(Say.Voice.ALICE)
                                        .build()
                        )
                        .build();

        return response.toXml();
    }
}
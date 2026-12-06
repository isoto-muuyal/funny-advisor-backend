package org.iss.funny_advisor.controllers;

import jakarta.validation.Valid;
import org.iss.funny_advisor.requests.MessageRequest;
import org.iss.funny_advisor.responses.MessageResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/messages")
public class MessageController {

    @PostMapping
    public ResponseEntity<MessageResponse> sendMessage(@Valid @RequestBody MessageRequest messageRequest){

        //TODO implement service and message

        return ResponseEntity.ok(new MessageResponse(new UUID(1, 1), ""));
    }

}

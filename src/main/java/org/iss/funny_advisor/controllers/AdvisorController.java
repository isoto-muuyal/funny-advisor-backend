package org.iss.funny_advisor.controllers;

import org.iss.funny_advisor.responses.MessageResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/advisor")
public class AdvisorController {

    @GetMapping("/give-advise")
    public MessageResponse getAdvise() {
        return new MessageResponse("Do not worry be happy!");
    }



}

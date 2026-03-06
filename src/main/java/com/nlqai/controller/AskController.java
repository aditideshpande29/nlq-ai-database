package com.nlqai.controller;

import com.nlqai.service.NLQService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/ask")
public class AskController {

    private final NLQService nlqService;

    public AskController(NLQService nlqService) {
        this.nlqService = nlqService;
    }

   @PostMapping
public Map<String, Object> askQuestion(@RequestBody Map<String, String> request) {
    return nlqService.generateResponse(request.get("question"));
}
}
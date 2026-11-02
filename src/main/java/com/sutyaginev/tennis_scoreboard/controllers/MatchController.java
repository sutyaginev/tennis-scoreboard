package com.sutyaginev.tennis_scoreboard.controllers;

import com.sutyaginev.tennis_scoreboard.dto.CreateMatchRequest;
import com.sutyaginev.tennis_scoreboard.dto.CreateMatchResponse;
import com.sutyaginev.tennis_scoreboard.service.CurrentMatchService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/matches")
public class MatchController {

    private final CurrentMatchService currentMatchService;

    @Autowired
    public MatchController(CurrentMatchService currentMatchService) {
        this.currentMatchService = currentMatchService;
    }

    @PostMapping(consumes = "application/json")
    public ResponseEntity<CreateMatchResponse> createMatch(@Valid @RequestBody CreateMatchRequest request) {
        UUID uuid = currentMatchService.createCurrentMatch(request.getFirstPlayerName(), request.getSecondPlayerName());

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new CreateMatchResponse(uuid));
    }
}

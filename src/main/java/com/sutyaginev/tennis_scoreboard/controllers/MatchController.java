package com.sutyaginev.tennis_scoreboard.controllers;

import com.sutyaginev.tennis_scoreboard.dto.AddPointRequest;
import com.sutyaginev.tennis_scoreboard.dto.CreateMatchRequest;
import com.sutyaginev.tennis_scoreboard.dto.CreateMatchResponse;
import com.sutyaginev.tennis_scoreboard.dto.MatchScoreResponse;
import com.sutyaginev.tennis_scoreboard.service.CurrentMatchService;
import com.sutyaginev.tennis_scoreboard.utils.MatchScoreMapper;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/matches")
public class MatchController {

    private final CurrentMatchService currentMatchService;

    @Autowired
    public MatchController(CurrentMatchService currentMatchService) {
        this.currentMatchService = currentMatchService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<MatchScoreResponse> getMatchScore(@PathVariable("id") UUID uuid) {

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(MatchScoreMapper.toMatchScoreResponse(currentMatchService.getCurrentMatch(uuid)));
    }

    @PostMapping(consumes = "application/json")
    public ResponseEntity<CreateMatchResponse> createMatch(@Valid @RequestBody CreateMatchRequest request) {
        UUID uuid = currentMatchService.createCurrentMatch(request.getFirstPlayerName(), request.getSecondPlayerName());

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new CreateMatchResponse(uuid));
    }

    @PostMapping(path = "/{uuid}/point", consumes = "application/json")
    public ResponseEntity<MatchScoreResponse> addPoint(@Valid @RequestBody AddPointRequest request,
                                                       @PathVariable("uuid") UUID uuid) {
        currentMatchService.addPointToPlayer(uuid, request.getName());

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(MatchScoreMapper.toMatchScoreResponse(currentMatchService.getCurrentMatch(uuid)));
    }
}

package com.sutyaginev.tennis_scoreboard.controllers;

import com.sutyaginev.tennis_scoreboard.dto.*;
import com.sutyaginev.tennis_scoreboard.service.CurrentMatchService;
import com.sutyaginev.tennis_scoreboard.service.MatchPage;
import com.sutyaginev.tennis_scoreboard.utils.MatchScoreMapper;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/matches")
public class MatchController {

    private final CurrentMatchService currentMatchService;
    private final int PAGE_SIZE = 10;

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

    @GetMapping
    public ResponseEntity<MatchesResponse> getAllMatches(
            @RequestParam(required = false, name = "page", defaultValue = "1") int page,
            @RequestParam(required = false, name = "player_name") String name
    ) {
        if (page < 1) {
            throw new IllegalArgumentException("Page number must be greater than zero");
        }

        MatchPage matchPage = currentMatchService.getMatchPage(page, PAGE_SIZE, name);

        List<MatchDTO> matches = matchPage.getMatches()
                .stream()
                .map(match -> new MatchDTO(match.getFirstPlayer().getName(),
                        match.getSecondPlayer().getName(),
                        match.getWinner().getName()))
                .toList();

        long totalPages = (long) Math.ceil((double) matchPage.getTotalMatches() / PAGE_SIZE);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(new MatchesResponse(matches, totalPages == 0 ? 0 : page, totalPages));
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
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(currentMatchService.addPointToPlayer(uuid, request.getName()));
    }
}

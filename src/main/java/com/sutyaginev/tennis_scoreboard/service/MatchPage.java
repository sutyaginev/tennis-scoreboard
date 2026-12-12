package com.sutyaginev.tennis_scoreboard.service;

import com.sutyaginev.tennis_scoreboard.dto.MatchDTO;

import java.util.List;

public class MatchPage {

    private final List<MatchDTO> matches;
    private final long totalMatches;

    public MatchPage(List<MatchDTO> matches, long totalMatches) {
        this.matches = matches;
        this.totalMatches = totalMatches;
    }

    public List<MatchDTO> getMatches() {
        return matches;
    }

    public long getTotalMatches() {
        return totalMatches;
    }
}

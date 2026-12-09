package com.sutyaginev.tennis_scoreboard.service;

import com.sutyaginev.tennis_scoreboard.model.Match;

import java.util.List;

public class MatchPage {

    private final List<Match> matches;
    private final long totalMatches;

    public MatchPage(List<Match> matches, long totalMatches) {
        this.matches = matches;
        this.totalMatches = totalMatches;
    }

    public List<Match> getMatches() {
        return matches;
    }

    public long getTotalMatches() {
        return totalMatches;
    }
}

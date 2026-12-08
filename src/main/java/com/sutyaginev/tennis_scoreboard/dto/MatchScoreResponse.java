package com.sutyaginev.tennis_scoreboard.dto;

public class MatchScoreResponse {
    private final PlayerScoreResponse firstPlayer;
    private final PlayerScoreResponse secondPlayer;
    private final String winnerName;

    public MatchScoreResponse(PlayerScoreResponse firstPlayer, PlayerScoreResponse secondPlayer, String winnerName) {
        this.firstPlayer = firstPlayer;
        this.secondPlayer = secondPlayer;
        this.winnerName = winnerName;
    }

    public PlayerScoreResponse getFirstPlayer() {
        return firstPlayer;
    }

    public PlayerScoreResponse getSecondPlayer() {
        return secondPlayer;
    }

    public String getWinnerName() {
        return winnerName;
    }
}

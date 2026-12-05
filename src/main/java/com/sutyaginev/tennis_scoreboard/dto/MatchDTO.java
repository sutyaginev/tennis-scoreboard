package com.sutyaginev.tennis_scoreboard.dto;

public class MatchDTO {
    private final String firstPlayerName;
    private final String secondPlayerName;
    private final String winnerName;

    public MatchDTO(String firstPlayerName, String secondPlayerName, String winnerName) {
        this.firstPlayerName = firstPlayerName;
        this.secondPlayerName = secondPlayerName;
        this.winnerName = winnerName;
    }

    public String getFirstPlayerName() {
        return firstPlayerName;
    }

    public String getSecondPlayerName() {
        return secondPlayerName;
    }

    public String getWinnerName() {
        return winnerName;
    }
}

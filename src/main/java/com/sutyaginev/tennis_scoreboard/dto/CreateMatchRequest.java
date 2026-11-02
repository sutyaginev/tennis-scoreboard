package com.sutyaginev.tennis_scoreboard.dto;

import jakarta.validation.constraints.NotBlank;

public class CreateMatchRequest {
    @NotBlank(message = "First player name can't be empty")
    private String firstPlayerName;
    @NotBlank(message = "Second player name can't be empty")
    private String secondPlayerName;

    public String getFirstPlayerName() {
        return firstPlayerName;
    }

    public String getSecondPlayerName() {
        return secondPlayerName;
    }

    public void setFirstPlayerName(String firstPlayerName) {
        this.firstPlayerName = firstPlayerName;
    }

    public void setSecondPlayerName(String secondPlayerName) {
        this.secondPlayerName = secondPlayerName;
    }
}

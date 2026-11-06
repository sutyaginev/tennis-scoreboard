package com.sutyaginev.tennis_scoreboard.dto;

import jakarta.validation.constraints.NotBlank;

public class AddPointRequest {
    @NotBlank(message = "Player name can't be empty")
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

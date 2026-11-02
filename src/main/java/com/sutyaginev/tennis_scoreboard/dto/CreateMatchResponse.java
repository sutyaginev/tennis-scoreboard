package com.sutyaginev.tennis_scoreboard.dto;

import java.util.UUID;

public class CreateMatchResponse {
    private final UUID id;

    public CreateMatchResponse(UUID id) {
        this.id = id;
    }

    public UUID getId() {
        return id;
    }
}

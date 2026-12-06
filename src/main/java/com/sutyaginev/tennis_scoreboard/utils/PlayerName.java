package com.sutyaginev.tennis_scoreboard.utils;

import java.util.Objects;

public final class PlayerName {
    private PlayerName() {
    }

    public static final int MAX_NAME_LENGTH = 50;

    public static String normalize(String name) {
        Objects.requireNonNull(name, "Player name can't be null");

        if (name.isBlank()) {
            throw new IllegalArgumentException("Names can't be empty");
        }

        if (name.trim().length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException("Player name must not exceed 50 characters");
        }

        return name.trim();
    }
}

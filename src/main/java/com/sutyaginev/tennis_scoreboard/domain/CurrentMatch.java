package com.sutyaginev.tennis_scoreboard.domain;

import java.util.Objects;
import java.util.Optional;

public class CurrentMatch {

    private final String firstName;
    private final String secondName;
    private final TennisMatch currentMatch = new TennisMatch();

    public CurrentMatch(String firstName, String secondName) {
        Objects.requireNonNull(firstName, "First player name can't be null");
        Objects.requireNonNull(secondName, "Second player name can't be null");

        if (firstName.isBlank() || secondName.isBlank()) {
            throw new IllegalArgumentException("Names can't be empty");
        }

        if (Objects.equals(firstName.trim(), secondName.trim())) {
            throw new IllegalArgumentException("Names can't be the same");
        }

        this.firstName = firstName.trim();
        this.secondName = secondName.trim();
    }

    public int getSideSets(String playerName) {
        return currentMatch.getSideSets(playerNameToSide(playerName));
    }

    public int getSideGames(String playerName) {
        return  currentMatch.getSideGames(playerNameToSide(playerName));
    }

    public Optional<RegularGamePoint> getSideGamePoints(String playerName) {
        return currentMatch.getSideGamePoints(playerNameToSide(playerName));
    }

    public Optional<Integer> getSideTieBreakPoints(String playerName) {
        return currentMatch.getSideTieBreakPoints(playerNameToSide(playerName));
    }

    public void addPointToPlayer(String playerName) {
        currentMatch.addPointToSide(playerNameToSide(playerName));
    }

    private Side playerNameToSide(String playerName) {
        Objects.requireNonNull(playerName, "Player name can't be null");

        if (playerName.equals(firstName)) {
            return Side.FIRST;
        }  else if (playerName.equals(secondName)) {
            return Side.SECOND;
        }  else {
            throw new IllegalArgumentException("Player name " + playerName + " not found");
        }
    }
}

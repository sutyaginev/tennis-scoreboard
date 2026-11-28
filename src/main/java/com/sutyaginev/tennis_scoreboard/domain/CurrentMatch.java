package com.sutyaginev.tennis_scoreboard.domain;

import java.util.Objects;
import java.util.Optional;

public class CurrentMatch {

    private final TennisMatch currentMatch;
    private final String firstPlayerName;
    private final String secondPlayerName;

    public CurrentMatch(String firstPlayerName, String secondPlayerName) {
        Objects.requireNonNull(firstPlayerName, "First player name can't be null");
        Objects.requireNonNull(secondPlayerName, "Second player name can't be null");

        if (firstPlayerName.isBlank() || secondPlayerName.isBlank()) {
            throw new IllegalArgumentException("Names can't be empty");
        }

        if (Objects.equals(firstPlayerName.trim(), secondPlayerName.trim())) {
            throw new IllegalArgumentException("Names can't be the same");
        }

        this.firstPlayerName = firstPlayerName.trim();
        this.secondPlayerName = secondPlayerName.trim();

        if (this.firstPlayerName.length() > 50 || this.secondPlayerName.length() > 50) {
            throw new IllegalArgumentException("Player name must not exceed 50 characters");
        }

        currentMatch = new TennisMatch();
    }

    public String getFirstPlayerName() {
        return firstPlayerName;
    }

    public String getSecondPlayerName() {
        return secondPlayerName;
    }

    public boolean isFinished() {
        return getWinner().isPresent();
    }

    public Optional<Side> getWinner() {
        return currentMatch.getWinner();
    }

    public int getSideSets(String playerName) {
        return currentMatch.getSideSets(playerNameToSide(playerName));
    }

    public int getSideGames(String playerName) {
        return currentMatch.getSideGames(playerNameToSide(playerName));
    }

    public Optional<RegularGamePoint> getSideGamePoints(String playerName) {
        return currentMatch.getSideGamePoints(playerNameToSide(playerName));
    }

    public Optional<Integer> getSideTieBreakPoints(String playerName) {
        return currentMatch.getSideTieBreakPoints(playerNameToSide(playerName));
    }

    public MatchState getMatchState() {
        return currentMatch.getMatchState();
    }

    public void addPointToPlayer(String playerName) {
        currentMatch.addPointToSide(playerNameToSide(playerName));
    }

    private Side playerNameToSide(String playerName) {
        Objects.requireNonNull(playerName, "Player name can't be null");

        if (playerName.equals(firstPlayerName)) {
            return Side.FIRST;
        } else if (playerName.equals(secondPlayerName)) {
            return Side.SECOND;
        } else {
            throw new IllegalArgumentException("Player name " + playerName + " not found");
        }
    }
}

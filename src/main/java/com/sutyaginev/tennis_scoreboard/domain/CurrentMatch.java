package com.sutyaginev.tennis_scoreboard.domain;

import com.sutyaginev.tennis_scoreboard.utils.PlayerName;

import java.util.Objects;
import java.util.Optional;

public class CurrentMatch {

    private final TennisMatch currentMatch;
    private final String firstPlayerName;
    private final String secondPlayerName;

    public CurrentMatch(String firstPlayerName, String secondPlayerName) {
        String normalFirstPlayerName = PlayerName.normalize(firstPlayerName);
        String normalSecondPlayerName = PlayerName.normalize(secondPlayerName);

        if (Objects.equals(normalFirstPlayerName, normalSecondPlayerName)) {
            throw new IllegalArgumentException("Names can't be the same");
        }

        this.firstPlayerName = normalFirstPlayerName;
        this.secondPlayerName = normalSecondPlayerName;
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

    public boolean addPointToPlayer(String playerName) {
        return currentMatch.addPointToSide(playerNameToSide(playerName));
    }

    private Side playerNameToSide(String playerName) {
        String normalPlayerName = PlayerName.normalize(playerName);

        if (normalPlayerName.equals(firstPlayerName)) {
            return Side.FIRST;
        } else if (normalPlayerName.equals(secondPlayerName)) {
            return Side.SECOND;
        } else {
            throw new IllegalArgumentException("Player name " + normalPlayerName + " not found");
        }
    }
}

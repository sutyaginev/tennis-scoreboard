package com.sutyaginev.tennis_scoreboard.utils;

import com.sutyaginev.tennis_scoreboard.domain.CurrentMatch;
import com.sutyaginev.tennis_scoreboard.domain.Side;
import com.sutyaginev.tennis_scoreboard.dto.MatchScoreResponse;
import com.sutyaginev.tennis_scoreboard.dto.PlayerScoreResponse;

import java.util.Optional;

public final class MatchScoreMapper {
    private MatchScoreMapper() {
    }

    public static MatchScoreResponse toMatchScoreResponse(CurrentMatch currentMatch) {
        String firstPlayerName = currentMatch.getFirstPlayerName();
        String secondPlayerName = currentMatch.getSecondPlayerName();

        PlayerScoreResponse firstPlayerScoreResponse = new PlayerScoreResponse(
                firstPlayerName,
                getDisplayGamePoints(currentMatch, firstPlayerName),
                currentMatch.getSideGames(firstPlayerName),
                currentMatch.getSideSets(firstPlayerName),
                getSideTieBreakPoints(currentMatch, firstPlayerName)
        );

        PlayerScoreResponse secondPlayerScoreResponse = new PlayerScoreResponse(
                secondPlayerName,
                getDisplayGamePoints(currentMatch, secondPlayerName),
                currentMatch.getSideGames(secondPlayerName),
                currentMatch.getSideSets(secondPlayerName),
                getSideTieBreakPoints(currentMatch, secondPlayerName)
        );


        return new MatchScoreResponse(
                firstPlayerScoreResponse,
                secondPlayerScoreResponse,
                getWinnerName(currentMatch)
        );
    }

    private static String getWinnerName(CurrentMatch currentMatch) {
        Optional<Side> winner = currentMatch.getWinner();

        if (winner.filter(side -> side == Side.FIRST).isPresent()) {
            return currentMatch.getFirstPlayerName();
        }

        if (winner.filter(side -> side == Side.SECOND).isPresent()) {
            return currentMatch.getSecondPlayerName();
        }

        return null;
    }

    private static String getDisplayGamePoints(CurrentMatch currentMatch, String playerName) {
        return currentMatch.getSideGamePoints(playerName)
                .map(point -> switch (point) {
                    case ZERO -> "0";
                    case FIFTEEN -> "15";
                    case THIRTY -> "30";
                    case FORTY -> "40";
                    case ADVANTAGE -> "AD";
                })
                .orElse(null);
    }

    private static Integer getSideTieBreakPoints(CurrentMatch currentMatch, String playerName) {
        return currentMatch.getSideTieBreakPoints(playerName).orElse(null);
    }
}

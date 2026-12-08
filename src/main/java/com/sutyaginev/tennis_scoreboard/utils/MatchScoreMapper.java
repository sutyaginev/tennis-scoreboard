package com.sutyaginev.tennis_scoreboard.utils;

import com.sutyaginev.tennis_scoreboard.domain.CurrentMatch;
import com.sutyaginev.tennis_scoreboard.domain.MatchState;
import com.sutyaginev.tennis_scoreboard.domain.RegularGamePoint;
import com.sutyaginev.tennis_scoreboard.domain.Side;
import com.sutyaginev.tennis_scoreboard.dto.MatchScoreResponse;
import com.sutyaginev.tennis_scoreboard.dto.PlayerScoreResponse;

public final class MatchScoreMapper {
    private MatchScoreMapper() {
    }

    public static MatchScoreResponse toMatchScoreResponse(CurrentMatch currentMatch) {
        String firstPlayerName = currentMatch.getFirstPlayerName();
        String secondPlayerName = currentMatch.getSecondPlayerName();
        MatchState matchState = currentMatch.getMatchState();

        PlayerScoreResponse firstPlayerScoreResponse = new PlayerScoreResponse(
                firstPlayerName,
                formatGamePoint(matchState.getFirstSidePoints()),
                matchState.getFirstSideGames(),
                matchState.getFirstSideSets(),
                matchState.getFirstSideTieBreakPoints());

        PlayerScoreResponse secondPlayerScoreResponse = new PlayerScoreResponse(
                secondPlayerName,
                formatGamePoint(matchState.getSecondSidePoints()),
                matchState.getSecondSideGames(),
                matchState.getSecondSideSets(),
                matchState.getSecondSideTieBreakPoints());

        return new MatchScoreResponse(
                firstPlayerScoreResponse,
                secondPlayerScoreResponse,
                formatWinnerName(currentMatch, matchState.getWinner().orElse(null))
        );
    }

    private static String formatGamePoint(RegularGamePoint points) {
        if (points == null) {
            return null;
        }

        return switch (points) {
            case ZERO -> "0";
            case FIFTEEN -> "15";
            case THIRTY -> "30";
            case FORTY -> "40";
            case ADVANTAGE -> "AD";
            case WON -> throw new IllegalStateException("Unexpected value: " + points);
        };
    }

    private static String formatWinnerName(CurrentMatch currentMatch, Side winner) {
        if (winner == null) {
            return null;
        }

        if (winner == Side.FIRST) {
            return currentMatch.getFirstPlayerName();
        } else if (winner == Side.SECOND) {
            return currentMatch.getSecondPlayerName();
        } else {
            throw new IllegalArgumentException("Invalid winner " + winner);
        }
    }
}

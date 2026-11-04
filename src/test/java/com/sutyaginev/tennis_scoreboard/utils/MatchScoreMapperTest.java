package com.sutyaginev.tennis_scoreboard.utils;

import com.sutyaginev.tennis_scoreboard.domain.CurrentMatch;
import com.sutyaginev.tennis_scoreboard.dto.MatchScoreResponse;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class MatchScoreMapperTest {

    private CurrentMatch currentMatch;

    @Test
    void newMatchMapsInitialScore() {
        currentMatch = new CurrentMatch("Ilya", "Vera");
        MatchScoreResponse matchScoreResponse = MatchScoreMapper.toMatchScoreResponse(currentMatch);
        assertEquals("Ilya", matchScoreResponse.getFirstPlayer().getName());
        assertEquals("Vera", matchScoreResponse.getSecondPlayer().getName());
        assertEquals("0", matchScoreResponse.getFirstPlayer().getPoints());
        assertEquals("0", matchScoreResponse.getSecondPlayer().getPoints());
        assertEquals(0, matchScoreResponse.getSecondPlayer().getGames());
        assertEquals(0, matchScoreResponse.getFirstPlayer().getGames());
        assertEquals(0, matchScoreResponse.getSecondPlayer().getSets());
        assertEquals(0, matchScoreResponse.getFirstPlayer().getSets());
        assertNull(matchScoreResponse.getFirstPlayer().getTieBreakPoints());
        assertNull(matchScoreResponse.getSecondPlayer().getTieBreakPoints());
        assertNull(matchScoreResponse.getWinnerName());
    }

    @Test
    void regularGamePointsAreMappedToDisplayValues() {
        currentMatch = new CurrentMatch("Ilya", "Vera");
        addPointsToPlayer("Ilya", 1);
        MatchScoreResponse matchScoreResponse = MatchScoreMapper.toMatchScoreResponse(currentMatch);
        assertEquals("15", matchScoreResponse.getFirstPlayer().getPoints());
        assertEquals("0", matchScoreResponse.getSecondPlayer().getPoints());
    }

    @Test
    void advantageIsMappedToAd() {
        currentMatch = new CurrentMatch("Ilya", "Vera");
        addPointsToPlayer("Ilya", 3);
        addPointsToPlayer("Vera", 3);
        addPointsToPlayer("Ilya", 1);
        MatchScoreResponse matchScoreResponse = MatchScoreMapper.toMatchScoreResponse(currentMatch);
        assertEquals("AD", matchScoreResponse.getFirstPlayer().getPoints());
        assertEquals("40", matchScoreResponse.getSecondPlayer().getPoints());
    }

    @Test
    void completedGameMapsUpdatedGamesAndNewGamePoints() {
        currentMatch = new CurrentMatch("Ilya", "Vera");
        addGamesToPlayer("Ilya", 1);
        MatchScoreResponse matchScoreResponse = MatchScoreMapper.toMatchScoreResponse(currentMatch);
        assertEquals(1, matchScoreResponse.getFirstPlayer().getGames());
        assertEquals(0, matchScoreResponse.getSecondPlayer().getGames());
        assertEquals("0", matchScoreResponse.getFirstPlayer().getPoints());
        assertEquals("0", matchScoreResponse.getSecondPlayer().getPoints());
    }

    @Test
    void tieBreakStartMapsTieBreakPointsInsteadOfGamePoints() {
        currentMatch = new CurrentMatch("Ilya", "Vera");
        addGamesToPlayer("Ilya", 5);
        addGamesToPlayer("Vera", 5);
        addGamesToPlayer("Ilya", 1);
        addGamesToPlayer("Vera", 1);
        MatchScoreResponse matchScoreResponse = MatchScoreMapper.toMatchScoreResponse(currentMatch);
        assertNull(matchScoreResponse.getFirstPlayer().getPoints());
        assertNull(matchScoreResponse.getSecondPlayer().getPoints());
        assertEquals(0, matchScoreResponse.getFirstPlayer().getTieBreakPoints());
        assertEquals(0, matchScoreResponse.getSecondPlayer().getTieBreakPoints());
    }

    @Test
    void ongoingTieBreakMapsCurrentPoints() {
        currentMatch = new CurrentMatch("Ilya", "Vera");
        addGamesToPlayer("Ilya", 5);
        addGamesToPlayer("Vera", 5);
        addGamesToPlayer("Ilya", 1);
        addGamesToPlayer("Vera", 1);
        addPointsToPlayer("Ilya", 2);
        MatchScoreResponse matchScoreResponse = MatchScoreMapper.toMatchScoreResponse(currentMatch);
        assertNull(matchScoreResponse.getFirstPlayer().getPoints());
        assertNull(matchScoreResponse.getSecondPlayer().getPoints());
        assertEquals(2, matchScoreResponse.getFirstPlayer().getTieBreakPoints());
        assertEquals(0, matchScoreResponse.getSecondPlayer().getTieBreakPoints());
    }

    @Test
    void finishedMatchWonByTieBreakMapsWinnerAndFinalPoints() {
        currentMatch = new CurrentMatch("Ilya", "Vera");
        addGamesToPlayer("Vera", 6);
        addGamesToPlayer("Ilya", 5);
        addGamesToPlayer("Vera", 5);
        addGamesToPlayer("Ilya", 1);
        addGamesToPlayer("Vera", 1);
        addPointsToPlayer("Ilya", 1);
        addPointsToPlayer("Vera", 7);
        MatchScoreResponse matchScoreResponse = MatchScoreMapper.toMatchScoreResponse(currentMatch);
        assertEquals("Vera", matchScoreResponse.getWinnerName());
        assertEquals(1, matchScoreResponse.getFirstPlayer().getTieBreakPoints());
        assertEquals(7, matchScoreResponse.getSecondPlayer().getTieBreakPoints());
        assertNull(matchScoreResponse.getFirstPlayer().getPoints());
        assertNull(matchScoreResponse.getSecondPlayer().getPoints());
        assertEquals(6, matchScoreResponse.getFirstPlayer().getGames());
        assertEquals(7, matchScoreResponse.getSecondPlayer().getGames());
        assertEquals(0, matchScoreResponse.getFirstPlayer().getSets());
        assertEquals(2, matchScoreResponse.getSecondPlayer().getSets());
    }

    private void addPointsToPlayer(String playerName, int points) {
        for (int i = 0; i < points; i++) {
            currentMatch.addPointToPlayer(playerName);
        }
    }

    private void addGamesToPlayer(String playerName, int games) {
        for (int i = 0; i < 4 * games; i++) {
            currentMatch.addPointToPlayer(playerName);
        }
    }
}
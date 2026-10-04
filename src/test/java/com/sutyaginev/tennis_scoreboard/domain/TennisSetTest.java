package com.sutyaginev.tennis_scoreboard.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class TennisSetTest {

    private TennisSet tennisSet;

    @BeforeEach
    void setUp() {
        tennisSet = new TennisSet();
    }

    @Test
    void threeWonPointsShouldNotIncrementGames() {
        for (int i = 0; i < 3; i++) {
            tennisSet.addPointToSide(Side.FIRST);
        }
        assertEquals(0, tennisSet.getSideGames(Side.FIRST));
        tennisSet.addPointToSide(Side.FIRST);
        assertEquals(1, tennisSet.getSideGames(Side.FIRST));
    }

    @Test
    void firstSideWinsGame() {
        addGamesToSide(Side.FIRST, 1);
        assertEquals(1, tennisSet.getSideGames(Side.FIRST));
    }

    @Test
    void firstSideWinsSet() {
        addGamesToSide(Side.FIRST, 6);
        assertEquals(6, tennisSet.getSideGames(Side.FIRST));
        assertTrue(tennisSet.isFinished());
        assertEquals(Optional.of(Side.FIRST), tennisSet.getWinner());
    }

    @Test
    void secondSideWinsSet() {
        addGamesToSide(Side.SECOND, 6);
        assertEquals(6, tennisSet.getSideGames(Side.SECOND));
        assertTrue(tennisSet.isFinished());
        assertEquals(Optional.of(Side.SECOND), tennisSet.getWinner());
    }

    @Test
    void setIsFinishedAfterSixFour() {
        addGamesToSide(Side.FIRST, 5);
        addGamesToSide(Side.SECOND, 4);
        addGamesToSide(Side.FIRST, 1);
        assertTrue(tennisSet.isFinished());
        assertEquals(Optional.of(Side.FIRST), tennisSet.getWinner());
    }

    @Test
    void setIsGoingOnAfterSixFive() {
        addGamesToSide(Side.FIRST, 5);
        addGamesToSide(Side.SECOND, 5);
        addGamesToSide(Side.FIRST, 1);
        assertFalse(tennisSet.isFinished());
        assertEquals(Optional.empty(), tennisSet.getWinner());
    }

    @Test
    void firstSideWinsSetAfterSevenFive() {
        addGamesToSide(Side.FIRST, 5);
        addGamesToSide(Side.SECOND, 5);
        addGamesToSide(Side.FIRST, 2);
        assertTrue(tennisSet.isFinished());
        assertEquals(Optional.of(Side.FIRST), tennisSet.getWinner());
    }

    @Test
    void secondSideWinsSetAfterSevenFive() {
        addGamesToSide(Side.FIRST, 5);
        addGamesToSide(Side.SECOND, 5);
        addGamesToSide(Side.SECOND, 2);
        assertTrue(tennisSet.isFinished());
        assertEquals(Optional.of(Side.SECOND), tennisSet.getWinner());
    }

    @Test
    void firstSideWinsTieBreak() {
        addGamesToSide(Side.FIRST, 5);
        addGamesToSide(Side.SECOND, 5);
        addGamesToSide(Side.FIRST, 1);
        addGamesToSide(Side.SECOND, 1);
        assertFalse(tennisSet.isFinished());
        assertTrue(tennisSet.isTieBreakGoing());
        addPointsToSide(Side.FIRST, 7);
        assertEquals(Optional.of(Side.FIRST), tennisSet.getWinner());
        assertFalse(tennisSet.isTieBreakGoing());
        assertTrue(tennisSet.isFinished());
        assertEquals(7, tennisSet.getSideGames(Side.FIRST));
        assertEquals(6, tennisSet.getSideGames(Side.SECOND));
        assertThrows(IllegalStateException.class, () -> tennisSet.addPointToSide(Side.FIRST));
    }

    @Test
    void secondSideWinsTieBreak() {
        addGamesToSide(Side.FIRST, 5);
        addGamesToSide(Side.SECOND, 5);
        addGamesToSide(Side.FIRST, 1);
        addGamesToSide(Side.SECOND, 1);
        assertFalse(tennisSet.isFinished());
        assertTrue(tennisSet.isTieBreakGoing());
        addPointsToSide(Side.SECOND, 7);
        assertEquals(Optional.of(Side.SECOND), tennisSet.getWinner());
        assertFalse(tennisSet.isTieBreakGoing());
        assertTrue(tennisSet.isFinished());
        assertEquals(6, tennisSet.getSideGames(Side.FIRST));
        assertEquals(7, tennisSet.getSideGames(Side.SECOND));
        assertThrows(IllegalStateException.class, () -> tennisSet.addPointToSide(Side.SECOND));
    }

    @Test
    void completedTieBreakKeepsFinalPointsAndHidesRegularGamePoints() {
        addGamesToSide(Side.FIRST, 5);
        addGamesToSide(Side.SECOND, 5);
        addGamesToSide(Side.FIRST, 1);
        addGamesToSide(Side.SECOND, 1);
        addPointsToSide(Side.FIRST, 7);
        assertEquals(Optional.empty(), tennisSet.getSideGamePoints(Side.FIRST));
        assertEquals(Optional.empty(), tennisSet.getSideGamePoints(Side.SECOND));
        assertEquals(Optional.of(7), tennisSet.getSideTieBreakPoints(Side.FIRST));
        assertEquals(Optional.of(0), tennisSet.getSideTieBreakPoints(Side.SECOND));
    }

    @Test
    void itIsImpossibleToAddPointAfterSetIsFinished() {
        addGamesToSide(Side.FIRST, 6);
        assertTrue(tennisSet.isFinished());
        assertThrows(IllegalStateException.class, () -> tennisSet.addPointToSide(Side.FIRST));
    }

    @Test
    void nullSideIsRejected() {
        assertThrows(NullPointerException.class, () -> tennisSet.addPointToSide(null));
    }

    @Test
    void itIsPossibleToGetSideScoreAfterSetIsFinished() {
        addGamesToSide(Side.FIRST, 6);
        assertTrue(tennisSet.isFinished());
        assertEquals(6, tennisSet.getSideGames(Side.FIRST));
        assertEquals(0, tennisSet.getSideGames(Side.SECOND));
    }

    private void addPointsToSide(Side side, int points) {
        for (int i = 0; i < points; i++) {
            tennisSet.addPointToSide(side);
        }
    }

    private void addGamesToSide(Side side, int games) {
        for (int i = 0; i < 4 * games; i++) {
            tennisSet.addPointToSide(side);
        }
    }
}
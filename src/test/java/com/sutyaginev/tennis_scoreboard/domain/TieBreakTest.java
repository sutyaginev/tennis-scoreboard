package com.sutyaginev.tennis_scoreboard.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class TieBreakTest {

    private TieBreak tieBreak;

    @BeforeEach
    void setUp() {
        tieBreak = new TieBreak();
    }

    @Test
    void initialScoreIsZeroZero() {
        assertEquals(0, tieBreak.getSidePoints(Side.FIRST));
        assertEquals(0, tieBreak.getSidePoints(Side.SECOND));
    }

    @Test
    void thereIsNoWinnerWhenScoreIsSixZero() {
        addPointsToSide(Side.FIRST, 6);
        assertFalse(tieBreak.isFinished());
        assertFalse(tieBreak.getWinner().isPresent());
    }

    @Test
    void firstSideWinsWhenScoreIsSevenZero() {
        addPointsToSide(Side.FIRST, 7);
        assertTrue(tieBreak.isFinished());
        assertEquals(Optional.of(Side.FIRST), tieBreak.getWinner());
    }

    @Test
    void secondSideWinsWhenScoreIsZeroSeven() {
        addPointsToSide(Side.SECOND, 7);
        assertTrue(tieBreak.isFinished());
        assertEquals(Optional.of(Side.SECOND), tieBreak.getWinner());
    }

    @Test
    void thereIsNoWinnerWhenScoreIsSevenSix() {
        addPointsToSide(Side.FIRST, 5);
        addPointsToSide(Side.SECOND, 6);
        addPointsToSide(Side.FIRST, 2);
        assertFalse(tieBreak.isFinished());
        assertFalse(tieBreak.getWinner().isPresent());
    }

    @Test
    void firstSideWinsWhenScoreIsEightSix() {
        addPointsToSide(Side.FIRST, 5);
        addPointsToSide(Side.SECOND, 6);
        addPointsToSide(Side.FIRST, 3);
        assertTrue(tieBreak.isFinished());
        assertEquals(Optional.of(Side.FIRST), tieBreak.getWinner());
    }

    @Test
    void secondSideWinsWhenScoreIsSixEight() {
        addPointsToSide(Side.SECOND, 5);
        addPointsToSide(Side.FIRST, 6);
        addPointsToSide(Side.SECOND, 3);
        assertTrue(tieBreak.isFinished());
        assertEquals(Optional.of(Side.SECOND), tieBreak.getWinner());
    }

    @Test
    void throwingIllegalStateExceptionWhenAddingPointAfterTieBreakIsFinished() {
        addPointsToSide(Side.FIRST, 7);
        assertTrue(tieBreak.isFinished());
        assertThrows(IllegalStateException.class, () -> tieBreak.addPointToSide(Side.FIRST));

    }

    @Test
    void methodThrowsNullPointerExceptionWhenPassingNull() {
        assertThrows(NullPointerException.class, () -> tieBreak.addPointToSide(null));
    }

    @Test
    void itIsPossibleToGetSideScoreAfterTieBreakIsFinished() {
        addPointsToSide(Side.FIRST, 7);
        assertEquals(7, tieBreak.getSidePoints(Side.FIRST));
        assertEquals(0, tieBreak.getSidePoints(Side.SECOND));
    }

    private void addPointsToSide(Side side, int points) {
        for (int i = 0; i < points; i++) {
            tieBreak.addPointToSide(side);
        }
    }
}
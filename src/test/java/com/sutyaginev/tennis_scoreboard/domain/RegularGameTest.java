package com.sutyaginev.tennis_scoreboard.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class RegularGameTest {

    private RegularGame regularGame;

    @BeforeEach
    void setUp() {
        regularGame = new RegularGame();
    }

    @Test
    void startScore() {
        assertEquals(Optional.of(RegularGamePoint.ZERO), regularGame.getSidePoints(Side.FIRST));
        assertEquals(Optional.of(RegularGamePoint.ZERO), regularGame.getSidePoints(Side.SECOND));
        assertFalse(regularGame.isFinished());
    }

    @Test
    void firstSideWinsPoint() {
        regularGame.addPointToSide(Side.FIRST);
        assertEquals(Optional.of(RegularGamePoint.FIFTEEN), regularGame.getSidePoints(Side.FIRST));
    }

    @Test
    void firstSideWinsThreePoints() {
        regularGame.addPointToSide(Side.FIRST);
        assertEquals(Optional.of(RegularGamePoint.FIFTEEN), regularGame.getSidePoints(Side.FIRST));
        regularGame.addPointToSide(Side.FIRST);
        assertEquals(Optional.of(RegularGamePoint.THIRTY), regularGame.getSidePoints(Side.FIRST));
        regularGame.addPointToSide(Side.FIRST);
        assertEquals(Optional.of(RegularGamePoint.FORTY), regularGame.getSidePoints(Side.FIRST));
    }

    @Test
    void firstSideWinsGameAfterWinningPointAtFortyLove() {
        for (int i = 0; i < 3; i++) {
            regularGame.addPointToSide(Side.FIRST);
        }
        regularGame.addPointToSide(Side.FIRST);
        assertEquals(Optional.of(Side.FIRST), regularGame.getWinner());
        assertTrue(regularGame.isFinished());
    }

    @Test
    void firstSideWinsGameAfterWinningPointAtFortyThirty() {
        addPointsToSides(2);
        regularGame.addPointToSide(Side.FIRST);
        regularGame.addPointToSide(Side.FIRST);
        assertEquals(Optional.of(Side.FIRST), regularGame.getWinner());
        assertTrue(regularGame.isFinished());
    }

    @Test
    void firstSideGetsAdvantageAfterWinningPointAtFortyForty() {
        addPointsToSides(3);
        regularGame.addPointToSide(Side.FIRST);
        assertEquals(Optional.of(RegularGamePoint.ADVANTAGE), regularGame.getSidePoints(Side.FIRST));
        assertEquals(Optional.of(RegularGamePoint.FORTY), regularGame.getSidePoints(Side.SECOND));
        assertFalse(regularGame.isFinished());
    }

    @Test
    void firstSideWinsGameAfterWinningPointAtAdvantage() {
        addPointsToSides(5);
        for (int i = 0; i < 2; i++) {
            regularGame.addPointToSide(Side.FIRST);
        }
        assertEquals(Optional.of(Side.FIRST), regularGame.getWinner());
        assertTrue(regularGame.isFinished());
    }

    @Test
    void firstSideLosesAdvantageAfterLosingPoint() {
        addPointsToSides(5);
        regularGame.addPointToSide(Side.FIRST);
        assertEquals(Optional.of(RegularGamePoint.ADVANTAGE), regularGame.getSidePoints(Side.FIRST));
        regularGame.addPointToSide(Side.SECOND);
        assertEquals(Optional.of(RegularGamePoint.FORTY), regularGame.getSidePoints(Side.FIRST));
    }

    @Test
    void secondSideWinsGameAfterWinningPointAtFortyLove() {
        for (int i = 0; i < 3; i++) {
            regularGame.addPointToSide(Side.SECOND);
        }
        regularGame.addPointToSide(Side.SECOND);
        assertEquals(Optional.of(Side.SECOND), regularGame.getWinner());
        assertTrue(regularGame.isFinished());
    }

    @Test
    void firstSideWinsGameAfterAdvantageDeuceChanges() {
        addPointsToSides(3);
        regularGame.addPointToSide(Side.FIRST);
        assertEquals(Optional.of(RegularGamePoint.ADVANTAGE), regularGame.getSidePoints(Side.FIRST));
        assertEquals(Optional.of(RegularGamePoint.FORTY), regularGame.getSidePoints(Side.SECOND));
        for (int i = 0; i < 2; i++) {
            regularGame.addPointToSide(Side.SECOND);
        }
        assertEquals(Optional.of(RegularGamePoint.FORTY), regularGame.getSidePoints(Side.FIRST));
        assertEquals(Optional.of(RegularGamePoint.ADVANTAGE), regularGame.getSidePoints(Side.SECOND));
        assertFalse(regularGame.isFinished());
        for (int i = 0; i < 3; i++) {
            regularGame.addPointToSide(Side.FIRST);
        }
        assertEquals(Optional.empty(), regularGame.getSidePoints(Side.FIRST));
        assertEquals(Optional.empty(), regularGame.getSidePoints(Side.SECOND));
        assertTrue(regularGame.isFinished());
        assertEquals(Optional.of(Side.FIRST), regularGame.getWinner());
    }

    @Test
    void emptySideScoreAfterGameIsFinished() {
        addPointsToSides(3);
        regularGame.addPointToSide(Side.FIRST);
        regularGame.addPointToSide(Side.FIRST);
        assertTrue(regularGame.isFinished());
        assertEquals(Optional.empty(), regularGame.getSidePoints(Side.FIRST));
        assertEquals(Optional.empty(), regularGame.getSidePoints(Side.SECOND));
    }

    @Test
    void throwingIllegalStateExceptionWhenAddingPointAfterGameIsFinished() {
        addPointsToSides(3);
        for (int i = 0; i < 2; i++) {
            regularGame.addPointToSide(Side.SECOND);
        }
        assertTrue(regularGame.isFinished());
        assertThrows(IllegalStateException.class, () -> regularGame.addPointToSide(Side.FIRST));
    }

    @Test
    void noWinnerAtFortyFortyOrAdvantageForty() {
        addPointsToSides(3);
        assertFalse(regularGame.getWinner().isPresent());
        regularGame.addPointToSide(Side.FIRST);
        assertFalse(regularGame.getWinner().isPresent());
    }

    @Test
    void methodsThrowNullPointerExceptionWhenPassingNull() {
        assertThrows(NullPointerException.class, () -> regularGame.addPointToSide(null));
        assertThrows(NullPointerException.class, () -> regularGame.getSidePoints(null));
    }

    private void addPointsToSides(int points) {
        for (int i = 0; i < points; i++) {
            regularGame.addPointToSide(Side.FIRST);
            regularGame.addPointToSide(Side.SECOND);
        }
    }
}
package com.sutyaginev.tennis_scoreboard.domain;

import com.sutyaginev.tennis_scoreboard.exception.MatchAlreadyFinishedException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;
import java.util.concurrent.*;

import static org.junit.jupiter.api.Assertions.*;

class TennisMatchTest {

    private TennisMatch tennisMatch;

    @BeforeEach
    void setUp() {
        tennisMatch = new TennisMatch();
    }

    @Test
    void newMatchHasZeroSetsAndNoWinner() {
        assertEquals(0, tennisMatch.getSideSets(Side.FIRST));
        assertEquals(0, tennisMatch.getSideSets(Side.SECOND));
        assertFalse(tennisMatch.isFinished());
    }

    @Test
    void pointsInUnfinishedSetDoNotIncrementSetScore() {
        tennisMatch.addPointToSide(Side.FIRST);
        tennisMatch.addPointToSide(Side.SECOND);
        assertEquals(0, tennisMatch.getSideSets(Side.FIRST));
        assertEquals(0, tennisMatch.getSideSets(Side.SECOND));
    }

    @Test
    void firstSideWinningOneSetDoesNotFinishMatch() {
        addSetsToSide(Side.FIRST, 1);
        assertEquals(1, tennisMatch.getSideSets(Side.FIRST));
        assertEquals(0, tennisMatch.getSideSets(Side.SECOND));
        assertFalse(tennisMatch.isFinished());
    }

    @Test
    void pointAfterFirstSetDoesNotCountPreviousSetAgain() {
        addSetsToSide(Side.FIRST, 1);
        assertEquals(1, tennisMatch.getSideSets(Side.FIRST));
        assertEquals(0, tennisMatch.getSideSets(Side.SECOND));
        tennisMatch.addPointToSide(Side.FIRST);
        assertEquals(1, tennisMatch.getSideSets(Side.FIRST));
        assertEquals(0, tennisMatch.getSideSets(Side.SECOND));
    }

    @Test
    void firstSideWinsMatchAfterTwoStraightSets() {
        addSetsToSide(Side.FIRST, 2);
        assertEquals(2, tennisMatch.getSideSets(Side.FIRST));
        assertEquals(0, tennisMatch.getSideSets(Side.SECOND));
        assertEquals(Optional.of(Side.FIRST), tennisMatch.getWinner());
        assertTrue(tennisMatch.isFinished());
    }

    @Test
    void matchContinuesWhenEachSideHasWonOneSet() {
        addSetsToSide(Side.FIRST, 1);
        addSetsToSide(Side.SECOND, 1);
        assertEquals(1, tennisMatch.getSideSets(Side.FIRST));
        assertEquals(1, tennisMatch.getSideSets(Side.SECOND));
        assertFalse(tennisMatch.isFinished());
    }

    @Test
    void firstSideWinsMatchTwoSetsToOne() {
        addSetsToSide(Side.SECOND, 1);
        addSetsToSide(Side.FIRST, 2);
        assertEquals(2, tennisMatch.getSideSets(Side.FIRST));
        assertEquals(1, tennisMatch.getSideSets(Side.SECOND));
        assertEquals(Optional.of(Side.FIRST), tennisMatch.getWinner());
        assertTrue(tennisMatch.isFinished());
    }

    @Test
    void secondSideWinsMatchTwoSetsToOne() {
        addSetsToSide(Side.FIRST, 1);
        addSetsToSide(Side.SECOND, 2);
        assertEquals(1, tennisMatch.getSideSets(Side.FIRST));
        assertEquals(2, tennisMatch.getSideSets(Side.SECOND));
        assertEquals(Optional.of(Side.SECOND), tennisMatch.getWinner());
        assertTrue(tennisMatch.isFinished());
    }

    @Test
    void addingPointAfterMatchIsFinishedThrowsException() {
        addSetsToSide(Side.FIRST, 2);
        assertTrue(tennisMatch.isFinished());
        assertThrows(MatchAlreadyFinishedException.class, () -> tennisMatch.addPointToSide(Side.SECOND));
    }

    @Test
    void addPointRejectsNullSide() {
        assertThrows(NullPointerException.class, () -> tennisMatch.addPointToSide(null));
    }

    @Test
    void getSideSetsRejectsNullSide() {
        assertThrows(NullPointerException.class, () -> tennisMatch.getSideSets(null));
    }

    @Test
    void setWonByTieBreakIsCountedOnceInMatch() {
        addGamesToSide(Side.FIRST, 5);
        addGamesToSide(Side.SECOND, 5);
        addGamesToSide(Side.FIRST, 1);
        addGamesToSide(Side.SECOND, 1);
        addPointsToSide(Side.FIRST, 7);
        addPointsToSide(Side.FIRST, 1);
        assertEquals(1, tennisMatch.getSideSets(Side.FIRST));
        assertEquals(0, tennisMatch.getSideSets(Side.SECOND));
    }

    @Test
    void newMatchHasZeroScoreAndNoTieBreak() {
        assertEquals(Optional.of(RegularGamePoint.ZERO), tennisMatch.getSideGamePoints(Side.FIRST));
        assertEquals(Optional.of(RegularGamePoint.ZERO), tennisMatch.getSideGamePoints(Side.SECOND));
        assertEquals(0, tennisMatch.getSideGames(Side.FIRST));
        assertEquals(0, tennisMatch.getSideGames(Side.SECOND));
        assertEquals(0, tennisMatch.getSideSets(Side.FIRST));
        assertEquals(0, tennisMatch.getSideSets(Side.SECOND));
        assertEquals(Optional.empty(), tennisMatch.getSideTieBreakPoints(Side.FIRST));
        assertEquals(Optional.empty(), tennisMatch.getSideTieBreakPoints(Side.SECOND));
    }

    @Test
    void winningGameIncrementsGamesAndStartsNewGameAtZero() {
        addPointsToSide(Side.SECOND, 4);
        assertEquals(0, tennisMatch.getSideGames(Side.FIRST));
        assertEquals(1, tennisMatch.getSideGames(Side.SECOND));
        assertEquals(Optional.of(RegularGamePoint.ZERO), tennisMatch.getSideGamePoints(Side.FIRST));
        assertEquals(Optional.of(RegularGamePoint.ZERO), tennisMatch.getSideGamePoints(Side.SECOND));
    }

    @Test
    void atSixAllTieBreakStartsAndRegularGamePointsAreUnavailable() {
        addGamesToSide(Side.FIRST, 5);
        addGamesToSide(Side.SECOND, 5);
        addGamesToSide(Side.FIRST, 1);
        addGamesToSide(Side.SECOND, 1);
        assertEquals(Optional.empty(), tennisMatch.getSideGamePoints(Side.FIRST));
        assertEquals(Optional.empty(), tennisMatch.getSideGamePoints(Side.SECOND));
        assertEquals(6, tennisMatch.getSideGames(Side.FIRST));
        assertEquals(6, tennisMatch.getSideGames(Side.SECOND));
        assertEquals(Optional.of(0), tennisMatch.getSideTieBreakPoints(Side.FIRST));
        assertEquals(Optional.of(0), tennisMatch.getSideTieBreakPoints(Side.SECOND));
        assertTrue(tennisMatch.isTieBreakGoing());
    }

    @Test
    void winningFirstSetIncrementsSetsAndStartsNewSetAtZero() {
        addGamesToSide(Side.FIRST, 6);
        assertEquals(1, tennisMatch.getSideSets(Side.FIRST));
        assertEquals(0, tennisMatch.getSideSets(Side.SECOND));
        assertEquals(0, tennisMatch.getSideGames(Side.FIRST));
        assertEquals(0, tennisMatch.getSideGames(Side.SECOND));
        assertEquals(Optional.of(RegularGamePoint.ZERO), tennisMatch.getSideGamePoints(Side.FIRST));
        assertEquals(Optional.of(RegularGamePoint.ZERO), tennisMatch.getSideGamePoints(Side.SECOND));
    }

    @Test
    void concurrentPointsAreBothCountedAcrossGameBoundary() throws Exception {
        addPointsToSide(Side.FIRST, 3);

        ExecutorService executor = Executors.newFixedThreadPool(2);
        CountDownLatch readyGate = new CountDownLatch(2);
        CountDownLatch startGate = new CountDownLatch(1);

        Runnable task = () -> {
            try {
                readyGate.countDown();
                startGate.await();
                tennisMatch.addPointToSide(Side.FIRST);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        };

        Future<?> future1 = executor.submit(task);
        Future<?> future2 = executor.submit(task);

        try {
            assertTrue(readyGate.await(2, TimeUnit.SECONDS));
            startGate.countDown();
            future1.get(2, TimeUnit.SECONDS);
            future2.get(2, TimeUnit.SECONDS);
        } catch (TimeoutException e) {
            fail("Тест завис!");
        } catch (ExecutionException e) {
            fail("Ошибка в методе: " + e.getCause());
        } finally {
            executor.shutdownNow();
        }

        assertEquals(1, tennisMatch.getSideGames(Side.FIRST));
        assertEquals(Optional.of(RegularGamePoint.FIFTEEN), tennisMatch.getSideGamePoints(Side.FIRST));
    }

    private void addPointsToSide(Side side, int points) {
        for (int i = 0; i < points; i++) {
            tennisMatch.addPointToSide(side);
        }
    }

    private void addGamesToSide(Side side, int games) {
        for (int i = 0; i < 4 * games; i++) {
            tennisMatch.addPointToSide(side);
        }
    }

    private void addSetsToSide(Side side, int sets) {
        for (int i = 0; i < sets; i++) {
            addGamesToSide(side, 6);
        }
    }
}
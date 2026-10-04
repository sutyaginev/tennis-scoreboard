package com.sutyaginev.tennis_scoreboard.domain;

import java.util.Objects;
import java.util.Optional;

public class TennisSet {

    private RegularGame currentGame = new RegularGame();
    private TieBreak tieBreak;
    private int firstSideGames;
    private int secondSideGames;

    public int getSideGames(Side side) {
        Objects.requireNonNull(side, "Side can't be null");

        if (side == Side.FIRST) {
            return firstSideGames;
        }

        return secondSideGames;
    }

    public Optional<RegularGamePoint> getSideGamePoints(Side side) {
        Objects.requireNonNull(side, "Side can't be null");

        if (isTieBreakGoing() || isTieBreakFinished()) {
            return Optional.empty();
        }

        if (side == Side.FIRST) {
            return currentGame.getSidePoints(Side.FIRST);
        }

        return currentGame.getSidePoints(Side.SECOND);
    }

    public Optional<Integer> getSideTieBreakPoints(Side side) {
        Objects.requireNonNull(side, "Side can't be null");

        if (!isTieBreakGoing() && !isTieBreakFinished()) {
            return Optional.empty();
        }

        if (side == Side.FIRST) {
            return Optional.of(tieBreak.getSidePoints(Side.FIRST));
        }

        return Optional.of(tieBreak.getSidePoints(Side.SECOND));
    }

    public void addPointToSide(Side side) {
        Objects.requireNonNull(side, "Side can't be null");
        checkIsFinished();

        if (!isTieBreakGoing()) {
            currentGame.addPointToSide(side);

            if (!currentGame.isFinished()) {
                return;
            }

            addGameToWinner(currentGame.getWinner().orElseThrow(() -> new IllegalStateException("Current game winner not found")));

            if (isFinished()) {
                return;
            }

            if (shouldStartTieBreak()) {
                tieBreak = new TieBreak();
                return;
            }

            currentGame = new RegularGame();
        } else {
            tieBreak.addPointToSide(side);

            if (!tieBreak.isFinished()) {
                return;
            }

            addGameToWinner(tieBreak.getWinner().orElseThrow(() -> new IllegalStateException("Tie break winner not found")));
        }
    }

    public boolean isTieBreakGoing() {
        return tieBreak != null && !tieBreak.isFinished();
    }

    public boolean isTieBreakFinished() {
        return tieBreak != null && tieBreak.isFinished();
    }

    public boolean isFinished() {
        return getWinner().isPresent();
    }

    public Optional<Side> getWinner() {
        if (isTieBreakFinished()) {
            return tieBreak.getWinner();
        }

        int gamesDiff = gamesDiff(firstSideGames, secondSideGames);

        if (firstSideGames >= 6 && gamesDiff >= 2) {
            return Optional.of(Side.FIRST);
        }

        if (secondSideGames >= 6 && gamesDiff <= -2) {
            return Optional.of(Side.SECOND);
        }

        return Optional.empty();
    }

    private boolean shouldStartTieBreak() {
        return firstSideGames == 6 && secondSideGames == 6;
    }

    private void checkIsFinished() {
        if (isFinished()) {
            throw new IllegalStateException("Set is already finished");
        }
    }

    private void addGameToWinner(Side winner) {
        if (Side.FIRST.equals(winner)) {
            firstSideGames++;
        } else if (Side.SECOND.equals(winner)) {
            secondSideGames++;
        }
    }

    private int gamesDiff(int playerGames, int opponentGames) {
        return playerGames - opponentGames;
    }
}

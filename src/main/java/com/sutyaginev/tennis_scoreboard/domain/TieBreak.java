package com.sutyaginev.tennis_scoreboard.domain;

import java.util.Objects;
import java.util.Optional;

public class TieBreak {

    private int firstSidePoints;
    private int secondSidePoints;

    public int getSidePoints(Side side) {
        Objects.requireNonNull(side, "Side can't be null");

        if (side == Side.FIRST) {
            return firstSidePoints;
        }

        return secondSidePoints;
    }

    public void addPointToSide(Side side) {
        Objects.requireNonNull(side, "Side can't be null");

        if (isFinished()) {
            throw new IllegalStateException("Tie break is already finished");
        }

        if (side == Side.FIRST) {
            firstSidePoints++;
        } else if (side == Side.SECOND) {
            secondSidePoints++;
        }
    }

    public Optional<Side> getWinner() {
        int pointsDiff = pointsDiff(firstSidePoints, secondSidePoints);

        if (firstSidePoints >= 7 && pointsDiff >= 2) {
            return Optional.of(Side.FIRST);
        }

        if (secondSidePoints >= 7 && pointsDiff <= -2) {
            return Optional.of(Side.SECOND);
        }

        return Optional.empty();
    }

    public boolean isFinished() {
        return getWinner().isPresent();
    }

    private int pointsDiff(int playerPoints, int opponentPoints) {
        return playerPoints - opponentPoints;
    }
}

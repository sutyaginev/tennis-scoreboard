package com.sutyaginev.tennis_scoreboard.domain;


import java.util.Objects;
import java.util.Optional;

public class RegularGame {

    private int firstSidePoints;
    private int secondSidePoints;

    public Optional<RegularGamePoint> getSidePoints(Side side) {
        Objects.requireNonNull(side, "Side can't be null");

        if (side == Side.FIRST) {
            return getSidePoints(firstSidePoints, secondSidePoints);
        }

        return getSidePoints(secondSidePoints, firstSidePoints);
    }

    public void addPointToSide(Side side) {
        Objects.requireNonNull(side, "Side can't be null");
        checkIsFinished();

        if (side == Side.FIRST) {
            firstSidePoints++;
        } else if (side == Side.SECOND) {
            secondSidePoints++;
        }
    }

    public Optional<Side> getWinner() {
        int pointsDiff = pointsDiff(firstSidePoints, secondSidePoints);

        if (firstSidePoints >= 4 && pointsDiff >= 2) {
            return Optional.of(Side.FIRST);
        }

        if (secondSidePoints >= 4 && pointsDiff <= -2) {
            return Optional.of(Side.SECOND);
        }

        return Optional.empty();
    }

    public boolean isFinished() {
        return getWinner().isPresent();
    }

    private void checkIsFinished() {
        if (isFinished()) {
            throw new IllegalStateException("Game is already finished");
        }
    }

    private int pointsDiff(int playerPoints, int opponentPoints) {
        return playerPoints - opponentPoints;
    }

    private Optional<RegularGamePoint> getSidePoints(int playerPoints, int opponentPoints) {
        if (isFinished()) {
            return Optional.empty();
        }

        if (playerPoints <= 3) {
            switch (playerPoints) {
                case 0:
                    return Optional.of(RegularGamePoint.ZERO);
                case 1:
                    return Optional.of(RegularGamePoint.FIFTEEN);
                case 2:
                    return Optional.of(RegularGamePoint.THIRTY);
                case 3:
                    return Optional.of(RegularGamePoint.FORTY);
                default:
                    throw new IllegalStateException("Invalid playerPoints: " + playerPoints);
            }
        }

        if (pointsDiff(playerPoints, opponentPoints) == 1) {
            return Optional.of(RegularGamePoint.ADVANTAGE);
        } else {
            return Optional.of(RegularGamePoint.FORTY);
        }
    }
}

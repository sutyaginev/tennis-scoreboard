package com.sutyaginev.tennis_scoreboard.domain;

import com.sutyaginev.tennis_scoreboard.exception.MatchAlreadyFinishedException;

import java.util.Objects;
import java.util.Optional;

public class TennisMatch {

    private TennisSet tennisSet = new TennisSet();
    private int firstSideSets;
    private int secondSideSets;

    public int getSideSets(Side side) {
        Objects.requireNonNull(side, "Side can't be null");

        if (side == Side.FIRST) {
            return firstSideSets;
        }

        return secondSideSets;
    }

    public int getSideGames(Side side) {
        Objects.requireNonNull(side, "Side can't be null");

        if (side == Side.FIRST) {
            return tennisSet.getSideGames(Side.FIRST);
        }

        return tennisSet.getSideGames(Side.SECOND);
    }

    public Optional<RegularGamePoint> getSideGamePoints(Side side) {
        Objects.requireNonNull(side, "Side can't be null");

        if (side == Side.FIRST) {
            return tennisSet.getSideGamePoints(Side.FIRST);
        }

        return tennisSet.getSideGamePoints(Side.SECOND);
    }

    public Optional<Integer> getSideTieBreakPoints(Side side) {
        Objects.requireNonNull(side, "Side can't be null");

        if (side == Side.FIRST) {
            return tennisSet.getSideTieBreakPoints(Side.FIRST);
        }

        return tennisSet.getSideTieBreakPoints(Side.SECOND);
    }

    public synchronized boolean addPointToSide(Side side) {
        Objects.requireNonNull(side, "Side can't be null");
        checkIsFinished();

        tennisSet.addPointToSide(side);

        if (!tennisSet.isFinished()) {
            return false;
        }

        addSetToWinner(tennisSet.getWinner().orElseThrow(() -> new IllegalStateException("Set winner not found")));

        if (isFinished()) {
            return true;
        }

        tennisSet = new TennisSet();

        return false;
    }

    public boolean isTieBreakGoing() {
        return tennisSet.isTieBreakGoing();
    }

    public boolean isFinished() {
        return getWinner().isPresent();
    }

    public Optional<Side> getWinner() {

        if (firstSideSets >= 2) {
            return Optional.of(Side.FIRST);
        }

        if (secondSideSets >= 2) {
            return Optional.of(Side.SECOND);
        }

        return Optional.empty();
    }

    public synchronized MatchState getMatchState() {
        return new MatchState(tennisSet.getSideGamePoints(Side.FIRST).orElse(null),
                tennisSet.getSideGamePoints(Side.SECOND).orElse(null),
                tennisSet.getSideTieBreakPoints(Side.FIRST).orElse(null),
                tennisSet.getSideTieBreakPoints(Side.SECOND).orElse(null),
                tennisSet.getSideGames(Side.FIRST),
                tennisSet.getSideGames(Side.SECOND),
                firstSideSets,
                secondSideSets,
                getWinner().orElse(null));
    }

    private void checkIsFinished() {
        if (isFinished()) {
            throw new MatchAlreadyFinishedException("Match is already finished");
        }
    }

    private void addSetToWinner(Side winner) {
        if (Side.FIRST.equals(winner)) {
            firstSideSets++;
        } else if (Side.SECOND.equals(winner)) {
            secondSideSets++;
        }
    }
}

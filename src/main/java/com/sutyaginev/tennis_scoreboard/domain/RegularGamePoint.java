package com.sutyaginev.tennis_scoreboard.domain;

public enum RegularGamePoint {
    ZERO,
    FIFTEEN,
    THIRTY,
    FORTY,
    ADVANTAGE,
    WON;

    public boolean isLessThanForty() {
        return this == ZERO || this == FIFTEEN || this == THIRTY;
    }

    public RegularGamePoint next() {
        return switch (this) {
            case ZERO -> FIFTEEN;
            case FIFTEEN -> THIRTY;
            case THIRTY -> FORTY;
            default -> throw new IllegalStateException();
        };
    }
}

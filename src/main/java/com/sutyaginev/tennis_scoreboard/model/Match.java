package com.sutyaginev.tennis_scoreboard.model;

import jakarta.persistence.*;

import java.util.Objects;

@Entity
@Table(name = "matches")
public class Match {
    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "player1", referencedColumnName = "id", nullable = false)
    private Player firstPlayer;

    @ManyToOne(optional = false)
    @JoinColumn(name = "player2", referencedColumnName = "id", nullable = false)
    private Player secondPlayer;

    @ManyToOne(optional = false)
    @JoinColumn(name = "winner", referencedColumnName = "id", nullable = false)
    private Player winner;

    protected Match() {
    }

    public Match(Player firstPlayer, Player secondPlayer, Player winner) {
        Objects.requireNonNull(firstPlayer, "First player can't be null");
        Objects.requireNonNull(secondPlayer, "Second player can't be null");
        Objects.requireNonNull(winner, "Winner can't be null");

        if (firstPlayer.equals(secondPlayer)) {
            throw new IllegalArgumentException("First and Second player can't be the same");
        }

        this.firstPlayer = firstPlayer;
        this.secondPlayer = secondPlayer;

        if (winner.equals(firstPlayer)) {
            this.winner = firstPlayer;
        } else if (winner.equals(secondPlayer)) {
            this.winner = secondPlayer;
        } else {
            throw new IllegalArgumentException("The winner must be one of the two players");
        }
    }

    public Long getId() {
        return id;
    }

    public Player getFirstPlayer() {
        return firstPlayer;
    }

    public Player getSecondPlayer() {
        return secondPlayer;
    }

    public Player getWinner() {
        return winner;
    }
}

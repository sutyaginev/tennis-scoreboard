package com.sutyaginev.tennis_scoreboard.model;

import com.sutyaginev.tennis_scoreboard.utils.PlayerName;
import jakarta.persistence.*;

import java.util.Objects;

@Entity
@Table(name = "players")
public class Player {
    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", length = PlayerName.MAX_NAME_LENGTH)
    private String name;

    protected Player() {
    }

    public Player(String name) {
        this.name = PlayerName.normalize(name);
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Player player = (Player) o;
        return Objects.equals(name, player.name);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(name);
    }
}

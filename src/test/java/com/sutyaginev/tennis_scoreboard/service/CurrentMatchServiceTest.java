package com.sutyaginev.tennis_scoreboard.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class CurrentMatchServiceTest {

    private CurrentMatchService currentMatchService;

    @BeforeEach
    void setUp() {
        currentMatchService = new CurrentMatchService();
    }

    @Test
    void creatingMatchReturnsId() {
        assertNotNull(currentMatchService.createCurrentMatch("Ilya", "Vera"));
    }

    @Test
    void differentMatchesReceiveDifferentIds() {
        UUID currentMatchUUIDOne = currentMatchService.createCurrentMatch("Ilya", "Vera");
        UUID currentMatchUUIDTwo = currentMatchService.createCurrentMatch("John", "Juliet");
        assertNotEquals(currentMatchUUIDOne, currentMatchUUIDTwo);
    }

    @Test
    void createdMatchCanBeFoundById() {
        UUID currentMatchUUID = currentMatchService.createCurrentMatch("Ilya", "Vera");
        assertTrue(currentMatchService.getCurrentMatch(currentMatchUUID).isPresent());
    }

    @Test
    void invalidPlayerNamesAreRejected() {
        assertThrows(IllegalArgumentException.class, () -> currentMatchService.createCurrentMatch("John", " "));
        assertThrows(NullPointerException.class, () -> currentMatchService.createCurrentMatch(null, "Juliet"));
    }

    @Test
    void findingUnknownMatchReturnsEmpty() {
        currentMatchService.createCurrentMatch("Ilya", "Vera");
        assertEquals(Optional.empty(), currentMatchService.getCurrentMatch(UUID.randomUUID()));
    }
}
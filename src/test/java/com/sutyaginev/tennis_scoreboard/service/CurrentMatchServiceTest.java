package com.sutyaginev.tennis_scoreboard.service;

import com.sutyaginev.tennis_scoreboard.domain.RegularGamePoint;
import com.sutyaginev.tennis_scoreboard.exception.NotFoundException;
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
        assertNotNull(currentMatchService.getCurrentMatch(currentMatchUUID));
    }

    @Test
    void invalidPlayerNamesAreRejected() {
        assertThrows(IllegalArgumentException.class, () -> currentMatchService.createCurrentMatch("John", " "));
        assertThrows(NullPointerException.class, () -> currentMatchService.createCurrentMatch(null, "Juliet"));
    }

    @Test
    void pointIsAddedOnlyToMatchWithGivenId() {
        UUID currentMatchUUIDOne = currentMatchService.createCurrentMatch("Ilya", "Vera");
        UUID currentMatchUUIDTwo = currentMatchService.createCurrentMatch("John", "Juliet");
        currentMatchService.addPointToPlayer(currentMatchUUIDOne, "Ilya");
        assertEquals(Optional.of(RegularGamePoint.FIFTEEN), currentMatchService.getCurrentMatch(currentMatchUUIDOne)
                .getSideGamePoints("Ilya"));
        assertEquals(Optional.of(RegularGamePoint.ZERO), currentMatchService.getCurrentMatch(currentMatchUUIDOne)
                .getSideGamePoints("Vera"));
        assertEquals(Optional.of(RegularGamePoint.ZERO), currentMatchService.getCurrentMatch(currentMatchUUIDTwo)
                .getSideGamePoints("John"));
        assertEquals(Optional.of(RegularGamePoint.ZERO), currentMatchService.getCurrentMatch(currentMatchUUIDTwo)
                .getSideGamePoints("Juliet"));
    }

    @Test
    void findingUnknownMatchThrowsNotFoundException() {
        currentMatchService.createCurrentMatch("Ilya", "Vera");
        assertThrows(NotFoundException.class, () -> currentMatchService.getCurrentMatch(UUID.randomUUID()));
    }

    @Test
    void unknownMatchCannotReceivePoint() {
        currentMatchService.createCurrentMatch("Ilya", "Vera");
        assertThrows(NotFoundException.class, () -> currentMatchService.addPointToPlayer(UUID.randomUUID(), "Ilya"));
    }
}
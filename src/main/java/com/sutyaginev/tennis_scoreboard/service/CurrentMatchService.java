package com.sutyaginev.tennis_scoreboard.service;

import com.sutyaginev.tennis_scoreboard.domain.CurrentMatch;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class CurrentMatchService {

    private final Map<UUID, CurrentMatch> currentMatches = new ConcurrentHashMap<>();

    public UUID createCurrentMatch(String firstSideName, String secondSideName) {
        CurrentMatch currentMatch = new CurrentMatch(firstSideName, secondSideName);
        UUID uuid = UUID.randomUUID();
        currentMatches.put(uuid, currentMatch);

        return uuid;
    }

    public Optional<CurrentMatch> getCurrentMatch(UUID uuid) {
        CurrentMatch currentMatch = currentMatches.get(uuid);

        if (currentMatch == null) {
            return Optional.empty();
        }

        return Optional.of(currentMatch);
    }
}

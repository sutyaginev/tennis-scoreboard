package com.sutyaginev.tennis_scoreboard.service;

import com.sutyaginev.tennis_scoreboard.domain.CurrentMatch;
import com.sutyaginev.tennis_scoreboard.exception.NotFoundException;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class CurrentMatchService {

    private final Map<UUID, CurrentMatch> currentMatches = new ConcurrentHashMap<>();

    public UUID createCurrentMatch(String firstSideName, String secondSideName) {
        CurrentMatch currentMatch = new CurrentMatch(firstSideName, secondSideName);
        UUID uuid = UUID.randomUUID();
        currentMatches.put(uuid, currentMatch);

        return uuid;
    }

    public CurrentMatch getCurrentMatch(UUID uuid) {
        CurrentMatch currentMatch = currentMatches.get(uuid);

        if (currentMatch == null) {
            throw new NotFoundException("Match not found");
        }

        return currentMatch;
    }

    public void addPointToPlayer(UUID uuid, String playerName) {
        getCurrentMatch(uuid).addPointToPlayer(playerName);
    }
}

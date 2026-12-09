package com.sutyaginev.tennis_scoreboard.service;

import com.sutyaginev.tennis_scoreboard.dao.MatchDAO;
import com.sutyaginev.tennis_scoreboard.dao.PlayerDAO;
import com.sutyaginev.tennis_scoreboard.domain.CurrentMatch;
import com.sutyaginev.tennis_scoreboard.domain.Side;
import com.sutyaginev.tennis_scoreboard.dto.MatchScoreResponse;
import com.sutyaginev.tennis_scoreboard.exception.NotFoundException;
import com.sutyaginev.tennis_scoreboard.model.Match;
import com.sutyaginev.tennis_scoreboard.model.Player;
import com.sutyaginev.tennis_scoreboard.utils.MatchScoreMapper;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class CurrentMatchService {

    MatchDAO matchDAO;
    PlayerDAO playerDAO;
    private final Map<UUID, CurrentMatch> currentMatches = new ConcurrentHashMap<>();

    public CurrentMatchService() {
    }

    @Autowired
    public CurrentMatchService(MatchDAO matchDAO, PlayerDAO playerDAO) {
        this.matchDAO = matchDAO;
        this.playerDAO = playerDAO;
    }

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

    @Transactional
    public MatchScoreResponse addPointToPlayer(UUID uuid, String playerName) {
        CurrentMatch currentMatch = getCurrentMatch(uuid);
        currentMatch.addPointToPlayer(playerName);

        if (currentMatch.isFinished()) {
            Player firstPlayer = playerDAO.getPlayerByName(currentMatch.getFirstPlayerName())
                    .orElseGet(() -> new Player(currentMatch.getFirstPlayerName()));

            Player secondPlayer = playerDAO.getPlayerByName(currentMatch.getSecondPlayerName())
                    .orElseGet(() -> new Player(currentMatch.getSecondPlayerName()));

            Player winner = currentMatch.getWinner().get() == Side.FIRST ? firstPlayer : secondPlayer;

            if (firstPlayer.getId() == null) {
                playerDAO.savePlayer(firstPlayer);
            }

            if (secondPlayer.getId() == null) {
                playerDAO.savePlayer(secondPlayer);
            }

            matchDAO.saveMatch(new Match(firstPlayer, secondPlayer, winner));
            currentMatches.remove(uuid);
        }

        return MatchScoreMapper.toMatchScoreResponse(currentMatch);
    }

    @Transactional
    public MatchPage getMatchPage(int pageNumber, int pageSize, String name) {
        return new MatchPage(getMatches(pageNumber, pageSize, name), getCount(name));
    }

    private List<Match> getMatches(int pageNumber, int pageSize, String name) {
        return matchDAO.findMatchPage((pageNumber - 1) * pageSize, pageSize, name);
    }

    private long getCount(String name) {
        return matchDAO.findCount(name);
    }
}

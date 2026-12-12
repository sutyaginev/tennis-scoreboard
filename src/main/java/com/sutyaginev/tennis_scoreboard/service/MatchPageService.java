package com.sutyaginev.tennis_scoreboard.service;

import com.sutyaginev.tennis_scoreboard.dao.MatchDAO;
import com.sutyaginev.tennis_scoreboard.dto.MatchDTO;
import com.sutyaginev.tennis_scoreboard.dto.MatchesResponse;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MatchPageService {

    MatchDAO matchDAO;
    private final int PAGE_SIZE = 10;

    public MatchPageService() {
    }

    @Autowired
    public MatchPageService(MatchDAO matchDAO) {
        this.matchDAO = matchDAO;
    }

    @Transactional
    public MatchesResponse getMatchResponse(int pageNumber, String name) {
        List<MatchDTO> matches = getMatches(pageNumber, name);
        long totalMatches = getCount(name);
        long totalPages = (long) Math.ceil((double) totalMatches / PAGE_SIZE);

        return new MatchesResponse(matches, totalPages == 0 ? 0 : pageNumber, totalPages);
    }

    private List<MatchDTO> getMatches(int pageNumber, String name) {
        return matchDAO.findMatchPage((pageNumber - 1) * PAGE_SIZE, PAGE_SIZE, name)
                .stream()
                .map(match -> new MatchDTO(match.getFirstPlayer().getName(),
                        match.getSecondPlayer().getName(),
                        match.getWinner().getName()))
                .toList();
    }

    private long getCount(String name) {
        return matchDAO.findCount(name);
    }
}

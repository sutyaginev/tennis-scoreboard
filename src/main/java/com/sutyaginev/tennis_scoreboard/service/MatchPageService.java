package com.sutyaginev.tennis_scoreboard.service;

import com.sutyaginev.tennis_scoreboard.dao.MatchDAO;
import com.sutyaginev.tennis_scoreboard.dto.MatchDTO;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MatchPageService {

    MatchDAO matchDAO;

    public MatchPageService() {
    }

    @Autowired
    public MatchPageService(MatchDAO matchDAO) {
        this.matchDAO = matchDAO;
    }

    @Transactional
    public MatchPage getMatchPage(int pageNumber, int pageSize, String name) {
        return new MatchPage(getMatches(pageNumber, pageSize, name), getCount(name));
    }

    private List<MatchDTO> getMatches(int pageNumber, int pageSize, String name) {
        return matchDAO.findMatchPage((pageNumber - 1) * pageSize, pageSize, name)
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

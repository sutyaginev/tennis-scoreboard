package com.sutyaginev.tennis_scoreboard.dao;

import com.sutyaginev.tennis_scoreboard.model.Player;
import jakarta.transaction.Transactional;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class PlayerDAO {

    private final SessionFactory sessionFactory;

    @Autowired
    public PlayerDAO(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    @Transactional
    public Optional<Player> getPlayer(Long id) {
        Session session = sessionFactory.getCurrentSession();
        return Optional.ofNullable(session.find(Player.class, id));
    }

    @Transactional
    public Optional<Player> getPlayerByName(String name) {
        return sessionFactory.getCurrentSession()
                .createQuery("from Player where name = :name", Player.class)
                .setParameter("name", name)
                .uniqueResultOptional();

    }

    @Transactional
    public void savePlayer(Player player) {
        Session session = sessionFactory.getCurrentSession();
        session.persist(player);
    }


}

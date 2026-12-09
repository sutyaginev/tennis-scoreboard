package com.sutyaginev.tennis_scoreboard.dao;

import com.sutyaginev.tennis_scoreboard.model.Match;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import jakarta.transaction.Transactional;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class MatchDAO {

    private final SessionFactory sessionFactory;

    @Autowired
    public MatchDAO(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    @Transactional
    public Optional<Match> getMatch(Long id) {
        Session session = sessionFactory.getCurrentSession();
        return Optional.ofNullable(session.find(Match.class, id));
    }

    @Transactional
    public void saveMatch(Match match) {
        Session session = sessionFactory.getCurrentSession();
        session.persist(match);
    }

    public List<Match> findMatchPage(int offset, int limit, String name) {
        Session session = sessionFactory.getCurrentSession();
        CriteriaBuilder cb = session.getCriteriaBuilder();
        CriteriaQuery<Match> query = cb.createQuery(Match.class);
        Root<Match> root = query.from(Match.class);

        root.fetch("firstPlayer");
        root.fetch("secondPlayer");
        root.fetch("winner");
        buildPlayerNamePredicate(cb, root, name).ifPresent(query::where);
        query.orderBy(cb.asc(root.get("id")));

        return session.createQuery(query)
                .setFirstResult(offset)
                .setMaxResults(limit)
                .getResultList();
    }

    public long findCount(String name) {
        Session session = sessionFactory.getCurrentSession();
        CriteriaBuilder cb = session.getCriteriaBuilder();
        CriteriaQuery<Long> query = cb.createQuery(Long.class);
        Root<Match> root = query.from(Match.class);

        query.select(cb.count(root));
        buildPlayerNamePredicate(cb, root, name).ifPresent(query::where);

        return session.createQuery(query)
                .uniqueResult();
    }

    private Optional<Predicate> buildPlayerNamePredicate(CriteriaBuilder cb, Root<Match> root, String name) {
        if (name != null && !name.isBlank()) {
            Predicate or = cb.or(
                    cb.equal(root.get("firstPlayer").get("name"), name),
                    cb.equal(root.get("secondPlayer").get("name"), name)
            );

            return Optional.of(or);
        }

        return Optional.empty();
    }
}

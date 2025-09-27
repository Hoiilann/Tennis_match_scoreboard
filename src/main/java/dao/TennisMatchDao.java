package dao;

import dto.MatchDto;
import entities.Match;
import entities.Player;
import liquibase.exception.LiquibaseException;
import lombok.RequiredArgsConstructor;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import utils.HibernateUtil;
import utils.LiquibaseUtil;

import javax.validation.ConstraintViolationException;
import java.util.List;

@RequiredArgsConstructor
public class TennisMatchDao {

    private static final String ID_FROM = "idFrom";
    private static final String ID_TO = "idTo";
    private static final String NAME = "name";

    private static final SessionFactory factory = HibernateUtil.getSessionFactory();

    private static Session session = null;
    private static Transaction transaction = null;

    static {
        try {
            LiquibaseUtil.startLiquibase();
        } catch (LiquibaseException e) {
            e.printStackTrace();
        }
    }

    public Player createPlayer (String name) {
        try{
            session = factory.openSession();
            transaction = session.beginTransaction();
            String SQL = "FROM Player WHERE name = :name ";
            Player player = (Player) session.createQuery(SQL)
                                    .setParameter(NAME,name)
                                    .uniqueResult();
            if (player == null) {
                player = new Player();
                player.setName(name);
                Long id = (Long) session.save(player);
                player.setId(id);
            }
            transaction.commit();
            return player;
        } catch (ConstraintViolationException e) {
            if (transaction != null) transaction.rollback();
            throw new ConstraintViolationException(e.getConstraintViolations());
        } catch (HibernateException e) {
            if (transaction != null) transaction.rollback();
            throw new HibernateException(e);
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw new RuntimeException();
        } finally {
            if (session != null) session.close();
        }
    }

    public void insertFinishedMatch (MatchDto matchDto) {
        try{
            session = factory.openSession();
            transaction = session.beginTransaction();
            Player playerOne = session.get(Player.class, matchDto.getPlayerOneId());
            Player playerTwo = session.get(Player.class, matchDto.getPlayerTwoId());
            Match match = new Match();
            match.setPlayerOne(playerOne);
            match.setPlayerTwo(playerTwo);
            if (playerOne.getId() == matchDto.getWinnerId()) {
                match.setWinner(playerOne);
            } else {
                match.setWinner(playerTwo);
            }
            session.persist(match);
            transaction.commit();
        } catch (ConstraintViolationException e) {
            if (transaction != null) transaction.rollback();
            throw new ConstraintViolationException(e.getConstraintViolations());
        } catch (HibernateException e) {
            if (transaction != null) transaction.rollback();
            throw new HibernateException(e);
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw new RuntimeException();
        } finally {
            if (session != null) session.close();
        }
    }

    public List<Match> getAllMatches(long idFrom, long idTo) {
        try  {
            session = factory.openSession();
            transaction = session.beginTransaction();
            String SQL = "FROM Match WHERE id BETWEEN :idFrom AND :idTo";
            List<Match> matches = (List<Match>) session.createQuery(SQL)
                                                       .setParameter(ID_FROM, idFrom)
                                                       .setParameter(ID_TO, idTo)
                                                       .getResultList();
            transaction.commit();
            session.close();
            return matches;
        } catch (ConstraintViolationException e) {
            if (transaction != null) transaction.rollback();
            throw new ConstraintViolationException(e.getConstraintViolations());
        } catch (HibernateException e) {
            if (transaction != null) transaction.rollback();
            throw new HibernateException(e);
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw new RuntimeException();
        } finally {
            if (session != null) session.close();
        }
    }

    public List<Match> getAllMatchesByName(long idFrom, long idTo, String name) {
        try  {
            session = factory.openSession();
            transaction = session.beginTransaction();
            String SQL = "FROM Match WHERE id BETWEEN :idFrom AND :idTo " +
                    "AND (playerOne.name = :name OR playerTwo.name = :name)";
            List<Match> matches = (List<Match>) session.createQuery(SQL)
                                                       .setParameter(ID_FROM, idFrom)
                                                       .setParameter(ID_TO, idTo)
                                                       .setParameter(NAME,name)
                                                       .getResultList();
            transaction.commit();
            return matches;
        } catch (ConstraintViolationException e) {
            if (transaction != null) transaction.rollback();
            throw new ConstraintViolationException(e.getConstraintViolations());
        } catch (HibernateException e) {
            if (transaction != null) transaction.rollback();
            throw new HibernateException(e);
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw new RuntimeException();
        } finally {
            if (session != null) session.close();
        }
    }
}


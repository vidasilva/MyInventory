package senac.myinventory.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.util.Collections;
import java.util.List;
import senac.myinventory.config.JPAUtil;
import senac.myinventory.persistence.Transaction;

public class TransactionJPA {

    public static boolean newTransaction(Transaction transaction) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(transaction);
            em.getTransaction().commit();
            return true;
        } catch (Exception ex) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            ex.printStackTrace();
            return false;
        } finally {
            JPAUtil.closeEntityManager();
        }
    }

    public static List<Transaction> getTransactionsWithinPeriod(String startDate, String endDate) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            TypedQuery<Transaction> query = em.createQuery(
                    "SELECT t FROM Transaction t WHERE t.date BETWEEN :startDate AND :endDate",
                    Transaction.class
            );
            query.setParameter("startDate", startDate);
            query.setParameter("endDate", endDate);
            return query.getResultList();
        } catch (Exception ex) {
            ex.printStackTrace();
            return Collections.emptyList();
        } finally {
            JPAUtil.closeEntityManager();
        }
    }

    public static Double getAllExpenses(String startDate, String endDate) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            Double query = em.createQuery("SELECT SUM(t.amount) FROM Transaction t WHERE t.date BETWEEN :startDate AND :endDate AND t.type = 'EXPENSE'", Double.class)
                    .setParameter("startDate", startDate)
                    .setParameter("endDate", endDate).getSingleResult();
            return query;
        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        } finally {
            JPAUtil.closeEntityManager();
        }
    }

    public static Double getAllIncome(String startDate, String endDate) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            double query = em.createQuery("SELECT SUM(t.amount) FROM Transaction t WHERE t.date BETWEEN :startDate AND :endDate AND t.type = 'INCOME'", Double.class)
                    .setParameter("startDate", startDate)
                    .setParameter("endDate", endDate).getSingleResult();
            return query;
        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        } finally {
            JPAUtil.closeEntityManager();
        }
    }

    public static List<String> getDates() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery("SELECT DISTINCT t.date FROM Transaction t", String.class)
                    .getResultList();
        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        } finally {
            JPAUtil.closeEntityManager();
        }
    }

    public static List<Transaction> transactionList() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery("SELECT t FROM Transaction t ORDER BY t.date DESC", Transaction.class).getResultList();
        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        } finally {
            JPAUtil.closeEntityManager();
        }
    }
}

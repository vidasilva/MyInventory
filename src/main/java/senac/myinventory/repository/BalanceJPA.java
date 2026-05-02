package senac.myinventory.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import javax.swing.JOptionPane;
import senac.myinventory.config.JPAUtil;
import senac.myinventory.persistence.Balance;

public class BalanceJPA {

    public static void insertBalance(Balance b) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(b);
            em.getTransaction().commit();
        } catch (Exception ex) {
            ex.printStackTrace();
        } finally {
            JPAUtil.closeEntityManager();
        }
    }

    public static Balance getBalance() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            Balance balance = em.createQuery("SELECT b FROM Balance b", Balance.class)
                    .getSingleResult();
            return balance;
        } catch (NoResultException ex) {
            JOptionPane.showMessageDialog(null, "No balance found in the database.", "Error", 0);
            return null;
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Failed to retrieve balance from the database.", "Error", 0);
            return null;
        } finally {
            JPAUtil.closeEntityManager();
        }
    }

    public static void updateBalance(Balance balance) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(balance);
            em.getTransaction().commit();
        } catch (Exception ex) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            ex.printStackTrace();
        } finally {
            JPAUtil.closeEntityManager();
        }
    }
}

package senac.myinventory.repository;

import senac.myinventory.config.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import java.util.List;
import javax.swing.JOptionPane;
import senac.myinventory.persistence.User;

public class UserJPA {

    public static User validateUser(User u) {
        EntityManager entityManager = JPAUtil.getEntityManager();
        try {
            List<User> userFound = entityManager
                    .createQuery("SELECT u FROM User u WHERE u.username = :username AND u.password = :password", User.class)
                    .setParameter("username", u.getUsername())
                    .setParameter("password", u.getPassword())
                    .getResultList();
            if (userFound.isEmpty()) {
                return null;
            } else {
                return userFound.get(0);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "ExceptionError.");
            return null;
        } finally {
            JPAUtil.closeEntityManager();
        }
    }

    public static boolean createUser(User user) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(user);
            em.getTransaction().commit();
        } catch (Exception ex) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            ex.printStackTrace();
            return false;
        } finally {
            JPAUtil.closeEntityManager();
        }
        return true;
    }

    public static boolean delete(long employeeId) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            Query query = em.createQuery("DELETE FROM User u WHERE u.employee.id = :employeeId")
                    .setParameter("employeeId", employeeId);
            int deletedCount = query.executeUpdate();
            if (deletedCount == 0) {
                em.getTransaction().rollback();
                return false;
            }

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
}

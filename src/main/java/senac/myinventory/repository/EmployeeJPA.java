package senac.myinventory.repository;

import senac.myinventory.config.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import senac.myinventory.persistence.Employee;

public class EmployeeJPA {

    public static boolean addEmployee(Employee employee) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(employee);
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

    public static boolean deleteEmployee(long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            Employee employee = em.find(Employee.class, id);

            if (employee == null) {
                return false;
            } else {
                em.remove(employee);
                em.getTransaction().commit();
                return true;
            }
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

    public static Long getTotalEmployee() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            Query query = em.createQuery("SELECT COUNT(*) FROM Employee");
            Long result = (Long) query.getSingleResult();
            return result != null ? result : 0l;
        } catch (Exception ex) {
            ex.printStackTrace();
            return 0l;
        } finally {
            JPAUtil.closeEntityManager();
        }
    }

}

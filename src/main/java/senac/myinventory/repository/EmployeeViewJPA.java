package senac.myinventory.repository;

import senac.myinventory.config.JPAUtil;
import jakarta.persistence.EntityManager;
import java.util.List;
import senac.myinventory.dto.EmployeeUserView;

public class EmployeeViewJPA {
    
    public static List<EmployeeUserView> getView() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            List<EmployeeUserView> tableView = em.createQuery("SELECT v FROM EmployeeUserView v")
                    .getResultList();
            return tableView;
        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        } finally {
            JPAUtil.closeEntityManager();
        }
    }
    
    public static EmployeeUserView search(String filter) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            EmployeeUserView result = em
                    .createQuery("SELECT v FROM EmployeeUserView v WHERE (:filter IS NOT null AND v.name LIKE :filter)", EmployeeUserView.class)
                    .setParameter("filter", "%" + filter + "%")
                    .getSingleResult();
            return result;
        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        } finally {
            JPAUtil.closeEntityManager();
        }
    }
}

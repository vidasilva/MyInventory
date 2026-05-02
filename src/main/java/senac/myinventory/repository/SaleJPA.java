package senac.myinventory.repository;

import senac.myinventory.config.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceException;
import java.util.List;
import senac.myinventory.persistence.CartItem;
import senac.myinventory.persistence.Sale;

public class SaleJPA {

    public static boolean registerSale(Sale sale, List<CartItem> items) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(sale);
            for (CartItem item : items) {
                item.setSale(sale);
                em.persist(item);
            }
            em.getTransaction().commit();
            return true;
        } catch (PersistenceException ex) {
            ex.printStackTrace();
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            return false;
        } finally {
            JPAUtil.closeEntityManager();
        }
    }

    public static List<Sale> getAllSales() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            List<Sale> list = em.createQuery("SELECT s FROM Sale s ORDER BY s.date DESC")
                    .getResultList();
            return list;
        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        } finally {
            JPAUtil.closeEntityManager();
        }
    }

    public static Sale searchSale(String filter) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            Sale result = em
                    .createQuery("SELECT s FROM Sale s WHERE (:filter IS NOT null AND s.date LIKE :filter)", Sale.class)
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

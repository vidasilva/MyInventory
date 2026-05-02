package senac.myinventory.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceException;
import senac.myinventory.config.JPAUtil;
import senac.myinventory.persistence.Price;

public class PriceJPA {

    public static boolean newPrice(Price p) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(p);
            em.getTransaction().commit();
            return true;
        } catch (PersistenceException ex) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            ex.printStackTrace();
            return false;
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

    public static boolean updatePrice(Price price, double newPrice) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            price.setPrice(newPrice);
            em.merge(price);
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

    public static Price findSalePrice(long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery("SELECT p FROM Price p WHERE p.product.id = :id AND p.priceType = 'SALE'", Price.class)
                    .setParameter("id", id)
                    .getSingleResult();
        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        } finally {
            JPAUtil.closeEntityManager();
        }
    }
}

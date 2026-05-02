package senac.myinventory.repository;

import senac.myinventory.config.JPAUtil;
import jakarta.persistence.EntityManager;
import java.util.List;
import javax.swing.JOptionPane;
import senac.myinventory.persistence.Order;
import senac.myinventory.persistence.OrderItem;

public class OrderJPA {

    public static boolean placeOrder(Order order, List<OrderItem> items) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(order);
            for (OrderItem orderList : items) {
                orderList.setOrder(order);
                em.persist(orderList);
            }
            em.getTransaction().commit();
            return true;
        } catch (Exception ex) {
            ex.printStackTrace();
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            return false;
        } finally {
            JPAUtil.closeEntityManager();
        }
    }

    public static void updateOrderStatus(Order order) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            order.setStatus("Completed");
            em.merge(order);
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

    public static Order getOrederById(long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.find(Order.class, id);
        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        } finally {
            JPAUtil.closeEntityManager();
        }
    }

    public static boolean deleteOrder(long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            Order order = em.find(Order.class, id);
            if (order != null) {
                em.remove(order);
                em.getTransaction().commit();
                return true;
            } else {
                JOptionPane.showMessageDialog(null, "Order with ID " + id + " does not exist.");
                return false;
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

    public static List<Order> getAllOrders() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            List<Order> list = em.createQuery("SELECT o FROM Order o ORDER BY o.date DESC")
                    .getResultList();
            return list;
        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        } finally {
            JPAUtil.closeEntityManager();
        }
    }
}

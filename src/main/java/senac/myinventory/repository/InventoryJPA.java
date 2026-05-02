package senac.myinventory.repository;

import senac.myinventory.config.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import java.util.List;
import senac.myinventory.dto.BuyPriceView;
import senac.myinventory.persistence.Inventory;
import senac.myinventory.dto.InventoryView;
import senac.myinventory.persistence.Order;
import senac.myinventory.persistence.OrderItem;
import senac.myinventory.persistence.Product;

public class InventoryJPA {

    public static boolean addNewProduct(Product product, Inventory stocklevel) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(product);
            em.persist(stocklevel);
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

    public static boolean deleteFromInventory(long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            Product product = em.find(Product.class, id);

            if (product == null) {
                return false;
            } else {
                em.remove(product);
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

    public static boolean updateProductPrice(int id, double price) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            Query query = em.createQuery("UPDATE Price p SET p.price = :price WHERE p.product_id = :id AND p.price_type = 'SALE'")
                    .setParameter(":id", id)
                    .setParameter(":price", price);
            int updatedCount = query.executeUpdate();
            if (updatedCount == 0) {
                em.getTransaction().rollback();
                return false;
            }
            return true;
        } catch (Exception ex) {
            ex.printStackTrace();
            return false;
        } finally {
            JPAUtil.closeEntityManager();
        }
    }

    public static Product findProduct(String filter) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            List<Product> product = em
                    .createQuery("SELECT p FROM Product p WHERE (:filter IS NOT null AND p.name LIKE :filter)", Product.class)
                    .setParameter("filter", "%" + filter + "%")
                    .getResultList();
            return product.get(0);
        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        } finally {
            JPAUtil.closeEntityManager();
        }
    }

    public static Product findProductById(long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            List<Product> product = em
                    .createQuery("SELECT p FROM Product p WHERE p.id = :id", Product.class)
                    .setParameter("id", id)
                    .getResultList();
            return product.get(0);
        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        } finally {
            JPAUtil.closeEntityManager();
        }
    }

    public static Product getProductBySupplier(long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            Query query = em.createQuery("SELECT p FROM Product p WHERE p.supplier.id = :id");
            query.setParameter("id", id);
            return (Product) query.getSingleResult();
        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        } finally {
            JPAUtil.closeEntityManager();
        }
    }

    public static Long getTotalStock() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            Query query = em.createQuery("SELECT SUM(i.stocklevel) FROM Inventory i");
            Long result = (Long) query.getSingleResult();
            return result != null ? result : 0l;
        } catch (Exception ex) {
            ex.printStackTrace();
            return 0l;
        } finally {
            JPAUtil.closeEntityManager();
        }
    }

    public static boolean updateStockLevels(long id, int updatedLevel) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            Query query = em.createQuery("UPDATE Inventory i SET i.stocklevel = :updatedLevel WHERE i.product.id = :id")
                    .setParameter("id", id)
                    .setParameter("updatedLevel", updatedLevel);
            int rowsUpdated = query.executeUpdate(); // Execute the update query
            em.getTransaction().commit();
            return rowsUpdated > 0; // Return true if rows were updated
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

    public static boolean updateInventoryLevels(Order order) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();

            List<OrderItem> orderList = order.getOrderItems();

            for (OrderItem item : orderList) {
                Product product = em.find(Product.class, item.getProduct().getId());
                int numberOfUnitsInOrder = item.getQuantity();
                Inventory stockLevel = product.getStockLevel();

                stockLevel.setStocklevel(stockLevel.getStocklevel() + numberOfUnitsInOrder);

                em.merge(product);
                em.merge(stockLevel);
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

    public static int getStockLevels(long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            Integer queryResult = em
                    .createQuery("SELECT i.stocklevel FROM Inventory i WHERE i.product.id = :id", Integer.class)
                    .setParameter("id", id)
                    .getSingleResult();
            return queryResult != null ? queryResult : 0;
        } catch (Exception ex) {
            ex.printStackTrace();
            return 0;
        } finally {
            JPAUtil.closeEntityManager();
        }
    }

    public static List<InventoryView> getView() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            List<InventoryView> tableView = em.createQuery("SELECT v FROM InventoryView v", InventoryView.class)
                    .getResultList();
            return tableView;
        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        } finally {
            JPAUtil.closeEntityManager();
        }
    }

    public static List<BuyPriceView> getBuyPriceView() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            List<BuyPriceView> tableView = em.createQuery("SELECT v FROM BuyPriceView v", BuyPriceView.class)
                    .getResultList();
            return tableView;
        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        } finally {
            JPAUtil.closeEntityManager();
        }
    }

    public static InventoryView searchProductView(String filter) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            InventoryView result = em
                    .createQuery("SELECT v FROM InventoryView v WHERE (:filter IS NOT null AND v.productName LIKE :filter)", InventoryView.class)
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

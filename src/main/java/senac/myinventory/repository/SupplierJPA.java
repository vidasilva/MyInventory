package senac.myinventory.repository;

import senac.myinventory.config.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.StoredProcedureQuery;
import java.util.List;
import javax.swing.JOptionPane;
import senac.myinventory.persistence.Inventory;
import senac.myinventory.persistence.Product;
import senac.myinventory.persistence.Supplier;

public class SupplierJPA {

    public static boolean newSupplierProduct(Supplier supp, Product product, Inventory stock) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction transaction = em.getTransaction();

        try {
            transaction.begin();
            product.setSupplier(supp);
            stock.setProduct(product);
            em.persist(product);
            em.persist(stock);

            transaction.commit();
            return true;
        } catch (Exception ex) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            ex.printStackTrace();
            return false;
        } finally {
            em.close();
        }
    }

    public static boolean addNewSupplier(Supplier supp) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(supp);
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

    public static Supplier findSupplierById(long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            List<Supplier> supp = em
                    .createQuery("SELECT s FROM Supplier s WHERE s.id = :id", Supplier.class)
                    .setParameter("id", id)
                    .getResultList();
            return supp.get(0);
        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        } finally {
            JPAUtil.closeEntityManager();
        }
    }

    public static boolean deleteSupplier(long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            Supplier supplier = em.find(Supplier.class, id);
            if (supplier != null) {
                em.remove(supplier);
                em.getTransaction().commit();
                return true;
            } else {
                JOptionPane.showMessageDialog(null, "Supplier with ID " + id + " does not exist.");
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

    public static boolean supplierExists(long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            List<Supplier> supp = em.createQuery("SELECT s FROM Supplier s WHERE s.id = :id", Supplier.class)
                    .setParameter("id", id)
                    .getResultList();
            return true;
        } catch (Exception ex) {
            ex.printStackTrace();
            return false;
        } finally {
            JPAUtil.closeEntityManager();
        }
    }

    public static Supplier findSupplierByName(String suppName) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery("SELECT s FROM Supplier s WHERE s.name = :suppName", Supplier.class)
                    .setParameter("suppName", suppName)
                    .getSingleResult();
        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        } finally {
            JPAUtil.closeEntityManager();
        }
    }

    public static List<Supplier> getSuppliers() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            List<Supplier> list = em.createQuery("SELECT s FROM Supplier s")
                    .getResultList();
            return list;
        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        } finally {
            JPAUtil.closeEntityManager();
        }
    }

    public static List<Product> getProductsBySupplier(Long suppId) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            StoredProcedureQuery query = em.createNamedStoredProcedureQuery("getProductsBySupplier");
            query.setParameter("supp_id", suppId);
            return query.getResultList();
        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        } finally {
            JPAUtil.closeEntityManager();
        }
    }
}

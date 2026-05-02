package senac.myinventory.repository;

import jakarta.persistence.EntityManager;
import java.util.List;
import senac.myinventory.config.JPAUtil;
import senac.myinventory.persistence.Report;
import senac.myinventory.persistence.Transaction;

public class ReportJPA {

    public static boolean writeReport(Report report, List<Transaction> receipts) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(report);
            for (Transaction t : receipts) {
                report.getTransactions().add(t);
            }
            em.merge(report);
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

    public static String getLatestReportDetails() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery("SELECT r.details FROM Report r ORDER BY r.date DESC", String.class)
                    .setMaxResults(1).getSingleResult();
        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        } finally {
            JPAUtil.closeEntityManager();
        }
    }

    public static List<Report> reportList() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.createQuery("SELECT r FROM Report r", Report.class)
                    .getResultList();
        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        }
    }
}

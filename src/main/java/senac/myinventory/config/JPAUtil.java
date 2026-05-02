package senac.myinventory.config;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JPAUtil {

    private static final String PERSISTENCE_UNIT = "myinventory-PU";
    private static EntityManager manager;
    private static EntityManagerFactory factory;

    public static EntityManager getEntityManager() {
        if (factory == null || !factory.isOpen()) {
            factory = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);
        }
        if (manager == null || !manager.isOpen()) {
            manager = factory.createEntityManager();
        }
        return manager;
    }

    public static void closeEntityManager() {
        if (manager.isOpen() && manager != null) {
            manager.close();
            factory.close();
        }
    }

    public static String javaToSql(String javaDate) {
        String[] chunks = javaDate.split("/");
        String sqlDate = chunks[2] + "-" + chunks[1] + "-" + chunks[0];
        return sqlDate;
    }

    public static String sqlToJava(String sqlDate) {
        String[] chunks = sqlDate.split("-");
        String javaDate = chunks[0] + "/" + chunks[1] + "/" + chunks[2];
        return javaDate;
    }
}

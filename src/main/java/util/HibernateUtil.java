package util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public final class HibernateUtil {
    private static final SessionFactory SESSION_FACTORY = buildSessionFactory();
    private HibernateUtil() {}

    private static SessionFactory buildSessionFactory() {
        String db = System.getProperty("tp.db", "h2");
        if (!"h2".equals(db) && !"mysql".equals(db)) {
            throw new IllegalArgumentException("tp.db doit être h2 ou mysql");
        }
        Configuration config = new Configuration().configure(
                "mysql".equals(db) ? "hibernate.cfg.xml" : "hibernate-h2.cfg.xml");
        if ("mysql".equals(db)) {
            String url = System.getenv("DB_URL");
            String user = System.getenv("DB_USER");
            String password = System.getenv("DB_PASSWORD");
            if (url != null) config.setProperty("hibernate.connection.url", url);
            if (user != null) config.setProperty("hibernate.connection.username", user);
            if (password != null) config.setProperty("hibernate.connection.password", password);
        }
        String sql = System.getProperty("tp.sql");
        if (sql != null) config.setProperty("hibernate.show_sql", sql);
        return config.buildSessionFactory();
    }

    public static SessionFactory getSessionFactory() { return SESSION_FACTORY; }
    public static void shutdown() { SESSION_FACTORY.close(); }
}

package test;

import entities.Salle;
import entities.Machine;
import services.SalleService;
import services.MachineService;
import util.HibernateUtil;
import org.hibernate.Session;
import java.sql.Date;
import java.time.LocalDate;

public class Test {
    private static void require(boolean result) {
        if (!result) throw new IllegalStateException("Échec de persistance");
    }

    public static void main(String[] args) {
        try {
            SalleService salles = new SalleService();
            MachineService machines = new MachineService();
            Salle s1 = new Salle("A1"), s2 = new Salle("B2");
            require(salles.create(s1)); require(salles.create(s2));
            LocalDate today = LocalDate.now();
            require(machines.create(new Machine("M123", Date.valueOf(today.minusDays(2)), s1)));
            require(machines.create(new Machine("M124", Date.valueOf(today.minusDays(1)), s2)));
            if (args.length > 0 && args[0].equals("tables")) {
                printTables();
            } else {
                System.out.println("Base : " + System.getProperty("tp.db", "h2"));
                System.out.println("=== Salles et machines ===");
                for (Salle s : salles.findAll()) {
                    System.out.println("Salle : " + s.getCode() + " (ID " + s.getId() + ")");
                    for (Machine m : s.getMachines()) {
                        System.out.println("  Machine : " + m.getRef() + " | " + m.getDateAchat());
                    }
                }
                Date debut = Date.valueOf("2010-01-01"), fin = Date.valueOf(today);
                System.out.println("=== Recherche HQL entre " + debut + " et " + fin + " ===");
                for (Machine m : machines.findBetweenDate(debut, fin)) {
                    System.out.println(m.getRef() + " achetée le " + m.getDateAchat());
                }
                System.out.println("Requête SQL native : " + machines.findBetweenDateNative(debut, fin).size() + " résultat(s)");
            }
        } finally {
            HibernateUtil.shutdown();
        }
    }

    private static void printTables() {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            s.doWork(c -> {
                System.out.println("SGBD : " + c.getMetaData().getDatabaseProductName());
                System.out.println("SQL > SELECT id, code FROM salles ORDER BY id");
                try (java.sql.Statement st = c.createStatement();
                     java.sql.ResultSet r = st.executeQuery("SELECT id, code FROM salles ORDER BY id")) {
                    System.out.printf("%-5s %-10s%n", "ID", "CODE");
                    while (r.next()) System.out.printf("%-5d %-10s%n", r.getInt(1), r.getString(2));
                }
                System.out.println("SQL > SELECT id, ref, dateAchat, salle_id FROM machine ORDER BY id");
                try (java.sql.Statement st = c.createStatement();
                     java.sql.ResultSet r = st.executeQuery("SELECT id, ref, dateAchat, salle_id FROM machine ORDER BY id")) {
                    System.out.printf("%-5s %-12s %-14s %-8s%n", "ID", "REF", "DATE_ACHAT", "SALLE_ID");
                    while (r.next()) System.out.printf("%-5d %-12s %-14s %-8d%n", r.getInt(1), r.getString(2), r.getDate(3), r.getInt(4));
                }
            });
        }
    }
}

# TP 4 — Hibernate : Salle et Machine

## Pré-requis
JDK 11 ou supérieur, Maven 3.8+ (pour compiler), MySQL 8 (pour la variante MySQL).
Hibernate 5.6.9.Final, JPA 2.2, MySQL Connector 8.0.29, H2 2.1.210 et JUnit 4.13.2.

## Structure
- src/main/java/dao : interface IDao.
- src/main/java/entities : Salle et Machine, relation OneToMany/ManyToOne.
- src/main/java/services : services CRUD, transactions et recherche HQL/SQL native.
- src/main/java/util : SessionFactory Hibernate.
- src/main/java/test : programme de démonstration.
- src/test/java/test : tests CRUD et de recherche.
- src/main/resources : configuration MySQL et alternative H2.

## Démarrage rapide (H2)
Le mode H2 en mémoire est le mode par défaut, sans installation de serveur. Les données disparaissent à l'arrêt du processus.
```sh
mvn clean test
mvn compile exec:java -Dexec.mainClass=test.Test
```

Le JAR précompilé est aussi fourni avec les bibliothèques. Ne pas déplacer dist/lib sans dist/hibernate-tp4.jar.
```sh
java -jar dist/hibernate-tp4.jar
java -jar dist/hibernate-tp4.jar tables
```
Pour afficher les requêtes SQL générées, ajouter `-Dtp.sql=true` avant `-jar`.

## Exécuter avec MySQL
1. Démarrer MySQL (par exemple via XAMPP) et exécuter database.sql dans phpMyAdmin.
2. Adapter les identifiants par variable d'environnement DB_USER, DB_PASSWORD et éventuellement DB_URL (ou modifier hibernate.cfg.xml puis reconstruire).
3. Exécuter depuis la racine du projet :
```sh
java -Dtp.db=mysql -jar dist/hibernate-tp4.jar
java -Dtp.db=mysql -jar dist/hibernate-tp4.jar tables
```
Avec PowerShell, par exemple :
```powershell
$env:DB_USER = "root"
$env:DB_PASSWORD = "votre_mot_de_passe"
java "-Dtp.db=mysql" -jar dist/hibernate-tp4.jar
```
Hibernate génère les tables grâce à hibernate.hbm2ddl.auto=update. Chaque exécution de la démonstration insère deux salles et deux machines.

## Résultats vérifiés
- CRUD Salle et Machine.
- Relation Salle/Machine, recherches entre deux dates en HQL et SQL native.
- 12 tests JUnit réussis.
- Compilation par ECJ avec cible Java 11 et exécution réelle avec Hibernate/H2. MySQL est configuré mais n'a pas été exécuté dans l'environnement de test.
- Les tests Maven utilisent toujours H2 afin de préserver une base MySQL existante.
<img width="313" height="98" alt="image" src="https://github.com/user-attachments/assets/f5f95c7b-7312-4768-a19f-a3dd208c2adb" />
<img width="313" height="98" alt="image" src="https://github.com/user-attachments/assets/e9d4f67d-9e1e-4e47-8487-9569e0ef10d7" />



package Repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DataBase {

    private static String url = "jdbc:mysql://172.18.0.2:3306/SmartLab"; // Vérifie l'IP et le port
    private static String user = "root";
    private static String password = "francky";

    public static Connection getConnection() throws SQLException {
        try {
            // Charger le driver MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Établir la connexion
            Connection conn = DriverManager.getConnection(url, user, password);
            System.out.println("Nouvelle connexion créée : " + conn);
            return conn;

        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            throw new SQLException("Driver MySQL introuvable");
        }
    }

    // Méthode principale juste pour tester la connexion
    public static void main(String[] args) {
        try {
            Connection conn = getConnection();
            conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

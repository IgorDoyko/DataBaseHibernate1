package util;

import org.hibernate.cfg.Configuration;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Util {

    private final String URL = "jdbc:postgresql://localhost:5432/UsersDataBase";
    private final String LOGIN = "postgres";
    private final String PASSWORD = "Nfqkth317";

    public Connection getPostgresqlConnection() {
        try {
            return DriverManager.getConnection(URL, LOGIN, PASSWORD);
        } catch (SQLException e) {
            throw new RuntimeException("Соединение с БД не установлено" + e.getMessage());
        }
    }

    public Configuration getConfiguration() {
        try {
            return new Configuration().configure("hibernate.cfg.xml");
        } catch (Exception e) {
            throw new RuntimeException("Соединение с Hibernate не установлено" + e.getMessage());
        }
    }
}
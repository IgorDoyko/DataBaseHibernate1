package dao;

import model.User;
import util.Util;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDaoJDBCImpl implements UserDao {

    private final Util util = new Util();

    public UserDaoJDBCImpl() {
    }

    public void createUsersTable() {
        String sql = "CREATE TABLE IF NOT EXISTS users (" +
                "id BIGSERIAL PRIMARY KEY, " +
                "name VARCHAR(20) NOT NULL, " +
                "lastName VARCHAR(20) NOT NULL, " +
                "age SMALLINT NOT NULL" +
                ")";
        try (Connection connection = util.getPostgresqlConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.execute();
        } catch (Exception e) {
            throw new RuntimeException("Таблица не создана" + e.getMessage());
        }
    }

    public void dropUsersTable() {
        String dropTable = "DROP TABLE IF EXISTS users";
        try (Connection connection = util.getPostgresqlConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(dropTable)) {
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Таблица не удалена" + e.getMessage());
        }
    }

    public void saveUser(String name, String lastName, byte age) {

        String saveUser = "INSERT INTO users (name, lastName, age) VALUES(?, ?, ?)";
        try (Connection connection = util.getPostgresqlConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(saveUser)) {
            preparedStatement.setString(1, name);
            preparedStatement.setString(2, lastName);
            preparedStatement.setByte(3, age);
            preparedStatement.executeUpdate();
            System.out.println("User с именем – " + name + " добавлен в базу данных");
        } catch (SQLException e) {
            throw new RuntimeException("Пользователь не добавлен" + e.getMessage());
        }
    }

    public void removeUserById(long id) {

        String removeUser = "DELETE FROM users WHERE id = ?";
        try (Connection connection = util.getPostgresqlConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(removeUser)) {
            preparedStatement.setLong(1, id);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Юзер не удален" + e.getMessage());
        }
    }

    public List<User> getAllUsers() {

        List<User> list = new ArrayList<>();
        String getUsers = "SELECT * FROM users";

        try (Connection connection = util.getPostgresqlConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(getUsers)) {

            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                long id = resultSet.getInt("id");
                String name = resultSet.getString("name");
                String lastName = resultSet.getString("lastName");
                byte age = resultSet.getByte("age");

                User user = new User();
                user.setId(id);
                user.setName(name);
                user.setLastName(lastName);
                user.setAge(age);

                list.add(user);
            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException("Информация о юзерах не получена" + e.getMessage());
        }
    }

    public void cleanUsersTable() {

        String cleanUsers = "TRUNCATE TABLE users";

        try (Connection connection = util.getPostgresqlConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(cleanUsers)) {

            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Строки не удалены" + e.getMessage());
        }
    }
}
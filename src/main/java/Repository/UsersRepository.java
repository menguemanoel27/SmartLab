package Repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class UsersRepository {
  private Connection connection;
  private Statement statement;
  private PreparedStatement preparedStatement;
  private String sql;
  public UsersRepository() {
    
    

  }

  public void createUser(String username , String password) throws SQLException {
      connection = DataBase.getConnection();
      sql = "INSERT INTO users (username, password) VALUES (?, ?)";
      preparedStatement = connection.prepareStatement(sql);
      preparedStatement.setString(1, username);
      preparedStatement.setString(2, password);
      preparedStatement.executeUpdate();
        System.out.println("User created successfully: " + username);
    }

    public void deleteUser(String username) throws SQLException {
      connection = DataBase.getConnection();
      sql = "DELETE FROM users WHERE username = ?";
      preparedStatement = connection.prepareStatement(sql);
      preparedStatement.setString(1, username);
      preparedStatement.executeUpdate();
        System.out.println("User deleted successfully: " + username);
    }   
  
  public void updateUser(String username, String newPassword) throws SQLException {
      connection = DataBase.getConnection();
      sql = "UPDATE users SET password = ? WHERE username = ?";
      preparedStatement = connection.prepareStatement(sql);
      preparedStatement.setString(1, newPassword);
      preparedStatement.setString(2, username);
      preparedStatement.executeUpdate();
        System.out.println("User updated successfully: " + username);
    }   

public void readUser(String username) throws SQLException {
    connection = DataBase.getConnection();
    sql = "SELECT * FROM users WHERE username = ?";
    preparedStatement = connection.prepareStatement(sql);
    preparedStatement.setString(1, username);
    ResultSet resultSet = preparedStatement.executeQuery();
    if (resultSet.next()) {
        String password = resultSet.getString("password");
        System.out.println("User found: " + username + ", Password: " + password);
    } else {
        System.out.println("User not found: " + username);
    }
}
}
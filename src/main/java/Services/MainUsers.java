package Services;

import java.sql.SQLException;

import Repository.UsersRepository;

public class MainUsers {
  public static void main(String[] args) throws SQLException {
    UsersRepository usersRepository = new UsersRepository();

    // Create a new user
    usersRepository.createUser("GIMS", "password123");

    
  }
}   
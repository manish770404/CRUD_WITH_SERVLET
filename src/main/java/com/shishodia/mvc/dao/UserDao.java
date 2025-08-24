package com.shishodia.mvc.dao;

import java.sql.SQLException;
import java.util.List;
import com.shishodia.mvc.model.User;

public interface UserDao {
    Boolean validate(User user) throws SQLException;

    int addUser(User u) throws SQLException;
    int updateUser(User u) throws SQLException;
    int deleteUser(String userName) throws SQLException;
    User findUser(String userName) throws SQLException;
    List<User> findAllUsers() throws SQLException;
}

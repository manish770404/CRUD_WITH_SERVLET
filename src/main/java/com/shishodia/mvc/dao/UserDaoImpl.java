package com.shishodia.mvc.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.shishodia.mvc.model.User;

public class UserDaoImpl implements UserDao {

    private final Connection con;

    public UserDaoImpl() throws ClassNotFoundException, SQLException {
        con = MyConnection.getConnection();
    }

    @Override
    public Boolean validate(User u) throws SQLException {
        String sql = "SELECT * FROM user2 WHERE userName=? AND userPassword=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, u.getUserName());
            ps.setString(2, u.getUserPassword());
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    @Override
    public int addUser(User u) throws SQLException {
        String sql = "INSERT INTO user2(userName, userPassword) VALUES(?,?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, u.getUserName());
            ps.setString(2, u.getUserPassword());
            return ps.executeUpdate();
        }
    }

    @Override
    public int updateUser(User u) throws SQLException {
        String sql = "UPDATE user2 SET userPassword=? WHERE userName=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, u.getUserPassword());
            ps.setString(2, u.getUserName());
            return ps.executeUpdate();
        }
    }

    @Override
    public int deleteUser(String userName) throws SQLException {
        String sql = "DELETE FROM user2 WHERE userName=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, userName);
            return ps.executeUpdate();
        }
    }

    @Override
    public User findUser(String userName) throws SQLException {
        String sql = "SELECT userName, userPassword FROM user2 WHERE userName=?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, userName);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    User u = new User();
                    u.setUserName(rs.getString("userName"));
                    u.setUserPassword(rs.getString("userPassword"));
                    return u;
                }
                return null;
            }
        }
    }

    @Override
    public List<User> findAllUsers() throws SQLException {
        String sql = "SELECT userName, userPassword FROM user2";
        List<User> list = new ArrayList<>();
        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                User u = new User();
                u.setUserName(rs.getString("userName"));
                u.setUserPassword(rs.getString("userPassword"));
                list.add(u);
            }
        }
        return list;
    }
}

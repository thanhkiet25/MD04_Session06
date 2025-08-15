package com.data.repository.imp;

import com.data.model.Customer;
import com.data.model.Role;
import com.data.repository.CustomerRepository;
import com.data.util.ConnectionDB;
import org.springframework.stereotype.Repository;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;

@Repository
public class CustomerRepositoryImp implements CustomerRepository {
    @Override
    public Customer login(String userName, String passWord) {
        try (Connection conn = ConnectionDB.getConnection();
             CallableStatement cs = conn.prepareCall("{call login(?,?)}")) {
            cs.setString(1, userName);
            cs.setString(2, passWord);
            ResultSet rs = cs.executeQuery();
            if (rs.next()) {
                Customer c = new Customer();
                c.setId(rs.getInt("id"));
                c.setUserName(rs.getString("userName"));
                c.setPassWord(rs.getString("passWord"));
                c.setEmail(rs.getString("email"));
                c.setPhone(rs.getString("phone"));
                c.setAddress(rs.getString("address"));
                c.setGender(rs.getString("gender"));
                c.setRole(Role.valueOf(rs.getString("role")));
                return c;
            } else {
                return null;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}

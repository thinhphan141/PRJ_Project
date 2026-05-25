/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import dbutils.DBUtils;
import dto.CustomerDTO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 *
 * @author Admin
 */
public class CustomerDAO {

    public CustomerDTO login(
            String phoneNumber,
            String password
    ) {

        CustomerDTO customer = null;

        String sql
                = "SELECT * "
                + "FROM Customers "
                + "WHERE PhoneNumber = ? "
                + "AND PasswordHash = ? "
                + "AND Status = 1";

        try {

            Connection cn = DBUtils.getConnection();

            PreparedStatement st = cn.prepareStatement(sql);

            st.setString(1, phoneNumber);

            st.setString(2, password);

            ResultSet table = st.executeQuery();

            if (table.next()) {

                customer = new CustomerDTO();

                customer.setCustomerID(table.getInt("CustomerID"));

                customer.setFullName(table.getString("FullName"));

                customer.setPhoneNumber(table.getString("PhoneNumber"));

                customer.setEmail(table.getString("Email"));

                customer.setPasswordHash(table.getString("PasswordHash"));

                customer.setAddress(table.getString("Address"));

                customer.setTierID(table.getInt("TierID"));

                customer.setCurrentPoints(table.getInt("CurrentPoints"));

                customer.setTotalBookings(table.getInt("TotalBookings"));

                customer.setTotalSpend(table.getDouble("TotalSpend"));

                customer.setStatus(table.getBoolean("Status"));

                customer.setCreatedAt(table.getTimestamp("CreatedAt"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return customer;
    }
}

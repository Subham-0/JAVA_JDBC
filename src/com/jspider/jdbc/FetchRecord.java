package com.jspider.jdbc;

import java.sql.*;

public class FetchRecord {
    public static void main(String[] args) throws SQLException {
        String url = "jdbc:mysql://localhost:3306/companydb";
        String username = "root";
        String password = "Run@0";

        try {
            Connection con = DriverManager.getConnection(url, username, password);
            PreparedStatement pst = con.prepareStatement("select * from companydb.emp");
            ResultSet result = pst.executeQuery();
            while (result.next()) {
                System.out.println(result.getInt("empid") + " " +
                        result.getString("ename") + " " +
                        result.getString("job") + " " +
                        result.getInt("salary") + " " +
                        result.getInt("deptno"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }
}

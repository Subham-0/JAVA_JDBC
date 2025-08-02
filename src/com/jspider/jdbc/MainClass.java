package com.jspider.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class MainClass {

    public static void main(String[] args) throws SQLException {
        String url = "jdbc:mysql://localhost:3306/companydb";
        String username = "root";
        String password = "Run@0";
        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("connected");
            String innerString = "insert into companydb.emp values(0,'manoj','Plastic Engineer',4500,42)";
            String updateStatement = "update companydb.emp set ename='Rajib' where empid=1";
            String deleteQuery = "delete from companydb.emp where empid=2";

            Statement st = con.createStatement();
            //st.execute(innerString);
            //st.execute(updateStatement);
            st.execute(deleteQuery);
            con.close();
            System.out.println("disconnect from mysql");
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }
}

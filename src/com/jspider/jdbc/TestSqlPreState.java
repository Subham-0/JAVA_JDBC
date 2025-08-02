package com.jspider.jdbc;

import java.sql.*;

public class TestSqlPreState {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/companydb";
        String username = "root";
        String password = "Run@0";
        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("connected");
            //String innerString = "insert into companydb.emp values(0,?,?,?,?)";


//            PreparedStatement pst = con.prepareStatement(innerString);
//            pst.setString(1, "raja");
//            pst.setString(2, "Clerk");
//            pst.setInt(3, 34000);
//            pst.setInt(4, 34);
//            pst.execute();

            //update
//            String updateQuery = "update companydb.emp set ename = ? where empid = ?";
//            PreparedStatement pst2 = con.prepareStatement(updateQuery);
//            pst2.setString(1,"Rahul");
//            pst2.setInt(2,3);
//            pst2.execute();

            //delete
//            String deleteQuery = "delete from companydb.emp where empid=?";
//            PreparedStatement pst3 = con.prepareStatement(deleteQuery);
//            pst3.setInt(1, 3);
//            pst3.execute();


        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


}

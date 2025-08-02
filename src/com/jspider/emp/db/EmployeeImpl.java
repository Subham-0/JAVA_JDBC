package com.jspider.emp.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class EmployeeImpl implements Empdb{
    private final String url = "jdbc:mysql://localhost:3306/companydb";
    private final String username = "root";
    private final String password = "Run@0";
    private Connection con;
    public void init(){
        try {
            if(con==null){
                con = DriverManager.getConnection(url,username,password);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    @Override
    public void addEmp(int empid, String ename, String job, int salary, int deptno) {
        System.out.println("emp added");
    }

    @Override
    public void deleteEmp(int empid) {
        System.out.println("emp deleted");
    }
}

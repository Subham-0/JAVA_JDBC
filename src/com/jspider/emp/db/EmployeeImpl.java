package com.jspider.emp.db;

import java.sql.*;

public class EmployeeImpl implements Empdb {
    private final String url = "jdbc:mysql://localhost:3306/companydb";
    private final String username = "root";
    private final String password = "Run@0";
    private Connection con;


    @Override
    public void init() {
        try {
            if (con == null) {
                con = DriverManager.getConnection(url, username, password);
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

    @Override
    public void saveAndUpdate() throws SQLException {
        con.setAutoCommit(false);
        Savepoint sp=null;
        try
        {
            PreparedStatement ps1 = con.prepareStatement("insert into emp values(0,?,?,?,?) ");
            ps1.setString(1,"Ram");
            ps1.setString(2,"Villain");
            ps1.setInt(3,3422);
            ps1.setInt(4,43);
            ps1.execute();

            sp=con.setSavepoint("SP1");

            PreparedStatement ps2 = con.prepareStatement("update emp set ename=? where empid=?");
            ps2.setString(1,"Sipu");
            ps2.setInt(2,45);
            ps2.executeUpdate();
            con.commit(); // if everything went well

        }
        catch(Exception e)
        {
            con.rollback(sp);
            con.rollback();
            System.out.println("Exception occurred: " + e.getMessage());
        }
        finally {
            con.setAutoCommit(true);
        }

    }

    @Override
    public void addBulkData() throws SQLException {
        PreparedStatement ps1=con.prepareStatement("insert into companydb.emp values(0,?,?,?,?) ");
        for(int i=0;i<=5;i++)
        {
            ps1.setString(1,"Ram"+i+1);
            ps1.setString(2,"Villain"+i*13);
            ps1.setInt(3,1000+500*i);
            ps1.setInt(4,100+i);
            ps1.addBatch();

        }
        ps1.executeBatch();

    }


}

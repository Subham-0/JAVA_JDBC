package com.jspider.emp.db;

import java.sql.SQLException;

public class Runner {
    public static void main(String[] args) {
        Empdb employee = new EmployeeImpl();
        employee.init();
//        employee.addEmp(0, "subham", "Manager", 23000, 34);
//        employee.deleteEmp(3);

        //for checking translation control in sql by
        try {
            employee.saveAndUpdate();
            employee.addBulkData();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


    }
}

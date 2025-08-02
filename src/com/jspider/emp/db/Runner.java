package com.jspider.emp.db;

public class Runner {
    public static void main(String[] args) {
        Empdb employee = new EmployeeImpl();
        //employee.init();
        employee.addEmp(0, "subham", "Manager", 23000, 34);
        employee.deleteEmp(3);
    }
}

package com.jspider.emp.db;

import java.sql.SQLException;

public interface Empdb {
    void init();
    void addEmp(int empid,String ename,String job,int salary,int deptno);
    void deleteEmp(int empid);
    void saveAndUpdate() throws SQLException;
    void addBulkData() throws SQLException;
}

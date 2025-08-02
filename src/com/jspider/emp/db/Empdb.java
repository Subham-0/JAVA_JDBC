package com.jspider.emp.db;

public interface Empdb {
    void addEmp(int empid,String ename,String job,int salary,int deptno);
    void deleteEmp(int empid);
}

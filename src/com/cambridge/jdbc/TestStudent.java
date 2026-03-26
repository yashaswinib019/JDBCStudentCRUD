package com.cambridge.jdbc;

public class TestStudent {
    public static void main(String[] args) {

        StudentDAO dao = new StudentDAO();
        dao.addStudent(1,"Yashaswini","yashu@gmail.com");
        dao.getStudentById(1);
        dao.updateStudentEmail(1,"mail@gmail.com");
        dao.getAllStudents();

      
    }
}
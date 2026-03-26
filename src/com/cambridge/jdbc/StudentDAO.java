package com.cambridge.jdbc;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
public class StudentDAO {

    String url = "jdbc:mysql://localhost:3306/studentdb";
    String username = "root";
    String password = "Chinnari2))5";
    public boolean addStudent(int id, String name, String email){
        try {
        	Connection con=DriverManager.getConnection(url,username,password);

            String query="INSERT INTO student VALUES(?, ?, ?)";
            PreparedStatement ps=con.prepareStatement(query);
            ps.setInt(1,id);
            ps.setString(2,name);
            ps.setString(3,email);
            int rows=ps.executeUpdate();
            con.close();
            if (rows>0)
                return true;
            else
                return false;

        } catch (Exception e) {
            System.out.println(e);
            return false;
        }
    }

    public void getStudentById(int id){

        try {
            Connection con=DriverManager.getConnection(url,username,password);

            String query="SELECT*FROM student WHERE id=?";
            PreparedStatement ps=con.prepareStatement(query);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                System.out.println(rs.getInt("id")+" "+rs.getString("name")+ " " +rs.getString("email"));
            }
            con.close();
        } catch (Exception e) {
           System.out.println(e);
        }
    }

    public void getAllStudents() {
        try {
            Connection con=DriverManager.getConnection(url,username,password);

            String query="SELECT*FROM student";
            PreparedStatement ps=con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println(rs.getInt("id")+ " " +rs.getString("name")+ " " +rs.getString("email"));
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
        public boolean updateStudentEmail(int id, String newEmail) {

            try {
                Connection con = DriverManager.getConnection(url,username,password);

                String query="UPDATE student SET email=? WHERE id=?";
                PreparedStatement ps=con.prepareStatement(query);
                ps.setString(1, newEmail);
                ps.setInt(2, id);
                int rows=ps.executeUpdate();
                con.close();
                if (rows > 0)
                    return true;
                else
                    return false;

            } catch (Exception e) {
                System.out.println(e);
                return false;
            }
        }
        
    
    }
    
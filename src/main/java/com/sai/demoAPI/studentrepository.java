package com.sai.demoAPI;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;
import java.util.*;

public class studentrepository {
    Connection con = null;

    public studentrepository() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/rest";
        String username = "root";
        String password = "password";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // ✅ updated driver
            con = DriverManager.getConnection(url, username, password);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public List<vbitstudent> getStudents() {
        List<vbitstudent> students = new ArrayList<>();
        String sql = "SELECT * FROM students";
        try {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                vbitstudent t = new vbitstudent();
                t.setId(rs.getInt(1));
                t.setName(rs.getString(2));
                t.setPoints(rs.getInt(3));
                students.add(t);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return students;
    }

    public vbitstudent getStudent(int id) {
        String sql = "SELECT * FROM students WHERE id=?"; // ✅ use ? not concatenation
        vbitstudent t = new vbitstudent();
        try {
            PreparedStatement st = con.prepareStatement(sql); // ✅ PreparedStatement
            st.setInt(1, id);
            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                t.setId(rs.getInt(1));
                t.setName(rs.getString(2));
                t.setPoints(rs.getInt(3));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return t;
    }

    public void create(vbitstudent t1) {
        System.out.println("=== CREATE CALLED ===");
        System.out.println("Received: " + t1.toString()); // check if data is coming in
        System.out.println("Connection: " + con);          // check if DB connected
        
        String sql = "INSERT INTO students(id, name, points) VALUES(?, ?, ?)";
        try {
            PreparedStatement st = con.prepareStatement(sql);
            st.setInt(1, t1.getId());
            st.setString(2, t1.getName());
            st.setInt(3, t1.getPoints());
            st.executeUpdate();
            System.out.println("=== INSERT SUCCESS ===");
        } catch (SQLException e) {
            System.out.println("=== INSERT FAILED ===");
            e.printStackTrace();
        }
    }
    public void update(vbitstudent t1) {
        System.out.println("=== UPDATE CALLED ===");
        System.out.println("Connection: " + con);          // check if DB connected
        
        String sql = "UPDATE students set name=?,points=? where id=?";
        try {
            PreparedStatement st = con.prepareStatement(sql);
            st.setString(1, t1.getName());
            st.setInt(2, t1.getPoints());
            st.setInt(3, t1.getId());
            st.executeUpdate();
            System.out.println("=== INSERT SUCCESS ===");
        } catch (SQLException e) {
            System.out.println("=== INSERT FAILED ===");
            e.printStackTrace();
        }
    }
    
    public void delete(vbitstudent t1) {
        System.out.println("=== DLETE CALLED ===");
        System.out.println("Connection: " + con);          // check if DB connected
        
        String sql = "DELETE FROM students where id=?";
        try {
            PreparedStatement st = con.prepareStatement(sql);
            st.setInt(1, t1.getId());
            st.executeUpdate();
            System.out.println("=== DELETE SUCCESS ===");
        } catch (SQLException e) {
            System.out.println("=== DELETE FAILED ===");
            e.printStackTrace();
        }
    }
}
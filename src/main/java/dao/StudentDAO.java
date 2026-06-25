package dao;

import db.DBConn;
import model.Student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    // ✅ INSERT STUDENT
    public boolean insertStudent(Student s) {
        boolean status = false;

        try {
            Connection con = DBConn.getConnection();
            String sql = "INSERT INTO student(name, rollno, location, branch) VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, s.getName());
            ps.setString(2, s.getRollno());
            ps.setString(3, s.getLocation());
            ps.setString(4, s.getBranch());

            int i = ps.executeUpdate();
            if (i > 0) status = true;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    // ✅ GET ALL STUDENTS
    public List<Student> getAllStudents() {
        List<Student> list = new ArrayList<>();

        try {
            Connection con = DBConn.getConnection();
            String sql = "SELECT * FROM student";

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Student s = new Student();
                s.setId(rs.getInt("id"));
                s.setName(rs.getString("name"));
                s.setRollno(rs.getString("rollno"));
                s.setLocation(rs.getString("location"));
                s.setBranch(rs.getString("branch"));

                list.add(s);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // ✅ GET STUDENT BY ID
    public Student getStudentById(int id) {
        Student s = null;

        try {
            Connection con = DBConn.getConnection();
            String sql = "SELECT * FROM student WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                s = new Student();
                s.setId(rs.getInt("id"));
                s.setName(rs.getString("name"));
                s.setRollno(rs.getString("rollno"));
                s.setLocation(rs.getString("location"));
                s.setBranch(rs.getString("branch"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return s;
    }

    // ✅ UPDATE STUDENT
    public boolean updateStudent(Student s) {
        boolean status = false;

        try {
            Connection con = DBConn.getConnection();
            String sql = "UPDATE student SET name=?, rollno=?, location=?, branch=? WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, s.getName());
            ps.setString(2, s.getRollno());
            ps.setString(3, s.getLocation());
            ps.setString(4, s.getBranch());
            ps.setInt(5, s.getId());

            int i = ps.executeUpdate();
            if (i > 0) status = true;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    // ✅ DELETE STUDENT
    public boolean deleteStudent(int id) {
        boolean status = false;

        try {
            Connection con = DBConn.getConnection();
            String sql = "DELETE FROM student WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            int i = ps.executeUpdate();
            if (i > 0) status = true;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }
}


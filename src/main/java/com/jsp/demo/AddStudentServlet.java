package com.jsp.demo;


import dao.StudentDAO;
import model.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import java.io.IOException;

public class AddStudentServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String rollno = request.getParameter("rollno");
        String location = request.getParameter("location");
        String branch = request.getParameter("branch");

        Student s = new Student(name, rollno, location, branch);

        StudentDAO dao = new StudentDAO();
        dao.insertStudent(s);

        response.sendRedirect("list");
    }
}


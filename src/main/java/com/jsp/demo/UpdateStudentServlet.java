package com.jsp.demo;


import dao.StudentDAO;
import model.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import java.io.IOException;

public class UpdateStudentServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        String name = request.getParameter("name");
        String rollno = request.getParameter("rollno");
        String location = request.getParameter("location");
        String branch = request.getParameter("branch");

        Student s = new Student(id, name, rollno, location, branch);

        StudentDAO dao = new StudentDAO();
        dao.updateStudent(s);

        response.sendRedirect("list");
    }
}

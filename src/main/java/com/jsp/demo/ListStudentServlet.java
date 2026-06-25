package com.jsp.demo;


import dao.StudentDAO;
import model.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

public class ListStudentServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        StudentDAO dao = new StudentDAO();
        List<Student> list = dao.getAllStudents();

        out.println("<html><head><title>Student List</title></head><body>");
        out.println("<h2>Student List</h2>");
        out.println("<a href='add.html'>+ Add New Student</a><br><br>");

        out.println("<table border='1' cellpadding='10'>");
        out.println("<tr>");
        out.println("<th>ID</th>");
        out.println("<th>Name</th>");
        out.println("<th>Roll No</th>");
        out.println("<th>Location</th>");
        out.println("<th>Branch</th>");
        out.println("<th>Action</th>");
        out.println("</tr>");

        for (Student s : list) {
            out.println("<tr>");
            out.println("<td>" + s.getId() + "</td>");
            out.println("<td>" + s.getName() + "</td>");
            out.println("<td>" + s.getRollno() + "</td>");
            out.println("<td>" + s.getLocation() + "</td>");
            out.println("<td>" + s.getBranch() + "</td>");
            out.println("<td>"
                    + "<a href='edit?id=" + s.getId() + "'>Edit</a> | "
                    + "<a href='delete?id=" + s.getId() + "' onclick=\"return confirm('Delete?')\">Delete</a>"
                    + "</td>");
            out.println("</tr>");
        }

        out.println("</table>");
        out.println("</body></html>");
    }
}


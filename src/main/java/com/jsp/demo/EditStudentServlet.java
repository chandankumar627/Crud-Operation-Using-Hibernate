package com.jsp.demo;


import dao.StudentDAO;
import model.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;

public class EditStudentServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        StudentDAO dao = new StudentDAO();
        Student s = dao.getStudentById(id);

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><head><title>Edit Student</title></head><body>");
        out.println("<h2>Edit Student</h2>");

        out.println("<form action='update' method='post'>");

        out.println("<input type='hidden' name='id' value='" + s.getId() + "'>");

        out.println("Name: <input type='text' name='name' value='" + s.getName() + "'><br><br>");
        out.println("Roll No: <input type='text' name='rollno' value='" + s.getRollno() + "'><br><br>");
        out.println("Location: <input type='text' name='location' value='" + s.getLocation() + "'><br><br>");
        out.println("Branch: <input type='text' name='branch' value='" + s.getBranch() + "'><br><br>");

        out.println("<button type='submit'>Update</button>");
        out.println("</form>");

        out.println("<br><a href='list'>Back</a>");
        out.println("</body></html>");
    }
}


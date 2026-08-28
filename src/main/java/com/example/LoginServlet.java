package com.example;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.ServletException;
//import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

 
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String url = "jdbc:mysql://localhost:3306/studentdb";
        String user = "root";
        String dbPassword = "";//give your Mysql password

        String sql = "SELECT * FROM users WHERE email=? AND password=?";

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con =
                DriverManager.getConnection(url, user, dbPassword);

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                out.println("<h2>Login Successful</h2>");

                out.println("<h3>Welcome " + rs.getString("name") + "</h3>");

                out.println("<p>Email: "
                        + rs.getString("email") + "</p>");

                out.println("<p>Contact: "
                        + rs.getString("contact") + "</p>");

                out.println("<p>Gender: "
                        + rs.getString("gender") + "</p>");

                out.println("<p>Date of Birth: "
                        + rs.getString("dob") + "</p>");

            } else {

                out.println("<h2>Wrong email or password</h2>");
                out.println("<a href='log_in.html'>Try Again</a>");

            }

            con.close();

        } catch (Exception e) {

            out.println("<h3>Error: " + e.getMessage() + "</h3>");

        }
    }
}
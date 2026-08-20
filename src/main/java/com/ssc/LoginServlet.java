package com.ssc;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class LoginServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        try {

            String name = request.getParameter("uname");
            String pass = request.getParameter("upass");

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/vcgfirst",
                    "root",
                    "root"
            );

            String sql = "SELECT * FROM sitaji WHERE uname=? AND upass=?";

            PreparedStatement st = con.prepareStatement(sql);

            st.setString(1, name);
            st.setString(2, pass);

            ResultSet rs = st.executeQuery();

            if (rs.next())
                response.sendRedirect("homepage.html");
            else
                out.println("<h1>Invalid username or password</h1>");

            rs.close();
            st.close();
            con.close();

        } catch (Exception e) {

            out.println("<h2>Exception is: " + e.getMessage() + "</h2>");
        }

        out.close();
    }
}
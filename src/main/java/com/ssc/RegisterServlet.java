package com.ssc;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class RegisterServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        try {

            String name = request.getParameter("uname");
            String email = request.getParameter("email");
            String num = request.getParameter("pnum");
            String add = request.getParameter("uadd");
            String pass = request.getParameter("upass");

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/vcgfirst",
                    "root",
                    "root"
            );

            String sql = "INSERT INTO sitaji(uname,email,pnum,uadd,upass) VALUES(?,?,?,?,?)";

            PreparedStatement st = con.prepareStatement(sql);

            st.setString(1, name);
            st.setString(2, email);
            st.setString(3, num);
            st.setString(4, add);
            st.setString(5, pass);

            int result = st.executeUpdate();

            if (result > 0)
                response.sendRedirect("login.html");
            else
                out.println("<h1>There is a problem</h1>");

            st.close();
            con.close();

        } catch (Exception e) {

            out.println("<h2>Exception is: " + e.getMessage() + "</h2>");
        }

        out.close();
    }
}
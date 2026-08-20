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

public class DeleteServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        try {

            String name = request.getParameter("uname");

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/vcgfirst",
                    "root",
                    "root"
            );

            String sql = "DELETE FROM sitaji WHERE uname=?";

            PreparedStatement st = con.prepareStatement(sql);

            st.setString(1, name);

            int result = st.executeUpdate();

            if (result > 0)
                out.println("<h1>Data Deleted Successfully</h1>");
            else
                out.println("<h1>User Not Found</h1>");

            st.close();
            con.close();

        } catch (Exception e) {

            out.println("<h2>Exception is: " + e.getMessage() + "</h2>");
        }

        out.close();
    }
}
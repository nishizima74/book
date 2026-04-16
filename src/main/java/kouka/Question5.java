package kouka;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.naming.InitialContext;
import javax.sql.DataSource;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import tool.Page;

@WebServlet(urlPatterns={"/kouka/Question5"})
public class Question5 extends HttpServlet {
    public void doGet(
        HttpServletRequest request, HttpServletResponse response
    ) throws ServletException, IOException {

        PrintWriter out = response.getWriter();
        Page.header(out);

        try {
            InitialContext ic = new InitialContext();
            DataSource ds = (DataSource)ic.lookup("java:/comp/env/jdbc/kouka");
            Connection con = ds.getConnection();

            // ---------- TEACHER 表 ----------
            PreparedStatement st = con.prepareStatement(
                "SELECT * FROM TEACHER"
            );
            ResultSet rs = st.executeQuery();

            out.println("<h2>TEACHERテーブル</h2>");
            out.println("<table border='1'>");
            out.println("<tr>");
            out.println("<th>USERID</th>");
            out.println("<th>USERNAME</th>");
            out.println("<th>MAILADDRESS</th>");
            out.println("</tr>");

            while (rs.next()) {
                out.println("<tr>");
                out.println("<td>" + rs.getInt("USERID") + "</td>");
                out.println("<td>" + rs.getString("USERNAME") + "</td>");
                out.println("<td>" + rs.getString("MAILADDRESS") + "</td>");
                out.println("</tr>");
            }

            out.println("</table>");
            st.close();

            //STUDENT

            PreparedStatement st2 = con.prepareStatement(
                "SELECT * FROM STUDENT ORDER BY STUDENTID"
            );
            ResultSet rs2 = st2.executeQuery();

            out.println("<h2>STUDENTテーブル</h2>");
            out.println("<table border='1'>");
            out.println("<tr>");
            out.println("<th>STUDENTID</th>");
            out.println("<th>STUDENTNAME</th>");
            out.println("<th>COURSE</th>");
            out.println("</tr>");

            while (rs2.next()) {
                out.println("<tr>");
                out.println("<td>" + rs2.getInt("STUDENTID") + "</td>");
                out.println("<td>" + rs2.getString("STUDENTNAME") + "</td>");
                out.println("<td>" + rs2.getString("COURSE") + "</td>");
                out.println("</tr>");
            }

            out.println("</table>");
            st2.close();


            con.close();

        } catch (Exception e) {
            e.printStackTrace(out);
        }

        Page.footer(out);
    }
}
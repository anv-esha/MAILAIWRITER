package com.quiz.mailaiwriter;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/history")

public class HistoryServlet extends HttpServlet {

    @Override

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)

            throws ServletException, IOException {

        try {

            HttpSession session =
                    request.getSession();

            int userId =
                    (int) session.getAttribute("userId");

            Connection con =
                    DBconnection.getConnection();

            String query =
                    "SELECT * FROM email_history WHERE userid=?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(1, userId);

            ResultSet rs =
                    ps.executeQuery();

            StringBuilder historyHtml =
                    new StringBuilder();

            while(rs.next()) {

                historyHtml.append(

                        "<div class='result-box'>"

                                + "<h3>"
                                + rs.getString("purpose")
                                + "</h3>"

                                + "<p>"
                                + rs.getString("generated_mail")
                                + "</p>"

                                + "<small>Tone: "
                                + rs.getString("tone")
                                + "</small>"

                                + "</div><br>"

                );

            }

            request.setAttribute(
                    "historyHtml",
                    historyHtml.toString()
            );

            request.getRequestDispatcher("history.jsp")
                    .forward(request, response);

        }

        catch (Exception e) {

            e.printStackTrace();

        }

    }
}
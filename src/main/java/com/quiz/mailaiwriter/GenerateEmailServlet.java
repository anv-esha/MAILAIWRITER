package com.quiz.mailaiwriter;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/generate-email")

public class GenerateEmailServlet extends HttpServlet {

    @Override

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)

            throws ServletException, IOException {

        String purpose =
                request.getParameter("purpose");

        String tone =
                request.getParameter("tone");

        String message =
                request.getParameter("message");

        try {

            HttpSession session =
                    request.getSession();

            int userId =
                    (int) session.getAttribute("userId");

            String prompt =

                    "Write a "
                            + tone
                            + " email for "
                            + purpose
                            + ". Details: "
                            + message;

            String generatedEmail =
                    GeminiService.generateEmail(prompt);

            Connection con =
                    DBconnection.getConnection();

            String query =

                    "INSERT INTO email_history"

                            + "(userid,purpose,tone,message,generated_mail) "

                            + "VALUES(?,?,?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(1, userId);

            ps.setString(2, purpose);

            ps.setString(3, tone);

            ps.setString(4, message);

            ps.setString(5, generatedEmail);

            ps.executeUpdate();

            request.setAttribute(
                    "generatedEmail",
                    generatedEmail
            );

            request.getRequestDispatcher("result.jsp")
                    .forward(request, response);

        }

        catch (Exception e) {

            e.printStackTrace();

        }

    }
}
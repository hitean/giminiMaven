package demoapi;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/ask")
public class GeminiServlet extends HttpServlet {

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String question =
                request.getParameter("question");

        String answer =
                apiService.getquestion(question);

        request.setAttribute("answer", answer);

        request.getRequestDispatcher("/result.jsp")
                .forward(request, response);
    }
}
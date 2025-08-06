package quizapp;

import java.io.IOException;
import java.util.List;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;

public class QuizServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

        List<Question> questions = QuizData.getQuestions();
        int score = 0;

        for(int i=0; i<questions.size(); i++){
            String answer = request.getParameter("q" + i);
            if(answer != null && Integer.parseInt(answer) == questions.get(i).getCorrectAnswer()){
                score++;
            }
        }

        request.setAttribute("score", score);
        RequestDispatcher rd = request.getRequestDispatcher("result.jsp");
        rd.forward(request, response);
    }
}

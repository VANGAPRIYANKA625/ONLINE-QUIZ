package quizapp;

import java.util.ArrayList;
import java.util.List;

public class QuizData {
    public static List<Question> getQuestions() {
        List<Question> list = new ArrayList<>();
        list.add(new Question("What is the capital of India?",
                new String[]{"Delhi", "Mumbai", "Chennai", "Kolkata"}, 1));
        list.add(new Question("2 + 2 = ?",
                new String[]{"3", "4", "5", "6"}, 2));
        list.add(new Question("Java is a ____?",
                new String[]{"Programming Language", "Car", "Fruit", "Game"}, 1));
        return list;
    }
}

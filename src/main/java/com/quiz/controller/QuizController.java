package com.quiz.controller;

import com.quiz.model.Question;
import com.quiz.model.QuizSession;
import com.quiz.service.QuestionService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class QuizController {

    @Autowired
    private QuestionService questionService;

    // ── Home page ──────────────────────────────────────────────────────────
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("totalAvailable", questionService.getTotalAvailable());
        return "home";
    }

    // ── Start quiz ─────────────────────────────────────────────────────────
    @PostMapping("/start")
    public String startQuiz(@RequestParam(defaultValue = "8") int questionCount,
                            HttpSession session) {
        List<Question> questions = questionService.getRandomizedQuestions(questionCount);
        session.setAttribute("quizSession", new QuizSession(questions));
        return "redirect:/quiz";
    }

    // ── Show current question ──────────────────────────────────────────────
    @GetMapping("/quiz")
    public String showQuestion(HttpSession session, Model model) {
        QuizSession quiz = (QuizSession) session.getAttribute("quizSession");
        if (quiz == null) return "redirect:/";
        if (quiz.isCompleted()) return "redirect:/results";

        model.addAttribute("question", quiz.getCurrentQuestion());
        model.addAttribute("questionNumber", quiz.getCurrentQuestionIndex() + 1);
        model.addAttribute("totalQuestions", quiz.getTotalQuestions());
        model.addAttribute("progress", quiz.getProgressPercent());
        model.addAttribute("isLast", quiz.getCurrentQuestionIndex() + 1 == quiz.getTotalQuestions());
        return "quiz";
    }

    // ── Submit answer ──────────────────────────────────────────────────────
    @PostMapping("/answer")
    public String submitAnswer(@RequestParam int questionId,
                               @RequestParam(required = false) Integer selectedAnswer,
                               HttpSession session) {
        QuizSession quiz = (QuizSession) session.getAttribute("quizSession");
        if (quiz == null) return "redirect:/";

        quiz.recordAnswer(questionId, selectedAnswer != null ? selectedAnswer : -1);
        session.setAttribute("quizSession", quiz);

        return quiz.isCompleted() ? "redirect:/results" : "redirect:/quiz";
    }

    // ── Results page ───────────────────────────────────────────────────────
    @GetMapping("/results")
    public String showResults(HttpSession session, Model model) {
        QuizSession quiz = (QuizSession) session.getAttribute("quizSession");
        if (quiz == null) return "redirect:/";

        model.addAttribute("quiz", quiz);
        model.addAttribute("questions", quiz.getQuestions());
        return "results";
    }

    // ── Restart ────────────────────────────────────────────────────────────
    @PostMapping("/restart")
    public String restart(HttpSession session) {
        session.removeAttribute("quizSession");
        return "redirect:/";
    }
}

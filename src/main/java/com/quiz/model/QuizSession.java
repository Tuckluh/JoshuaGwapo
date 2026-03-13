package com.quiz.model;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class QuizSession {
    private List<Question> questions;
    private Map<Integer, Integer> userAnswers; // questionId -> answerIndex
    private int currentQuestionIndex;
    private boolean completed;

    public QuizSession(List<Question> questions) {
        this.questions = questions;
        this.userAnswers = new HashMap<>();
        this.currentQuestionIndex = 0;
        this.completed = false;
    }

    public List<Question> getQuestions() { return questions; }
    public Map<Integer, Integer> getUserAnswers() { return userAnswers; }
    public int getCurrentQuestionIndex() { return currentQuestionIndex; }
    public boolean isCompleted() { return completed; }

    public Question getCurrentQuestion() {
        if (currentQuestionIndex < questions.size()) {
            return questions.get(currentQuestionIndex);
        }
        return null;
    }

    public void recordAnswer(int questionId, int answerIndex) {
        userAnswers.put(questionId, answerIndex);
        currentQuestionIndex++;
        if (currentQuestionIndex >= questions.size()) {
            completed = true;
        }
    }

    public int getScore() {
        int score = 0;
        for (Question q : questions) {
            Integer answer = userAnswers.get(q.getId());
            if (answer != null && answer == q.getCorrectAnswerIndex()) score++;
        }
        return score;
    }

    public int getTotalQuestions() { return questions.size(); }

    public boolean wasAnswerCorrect(int questionId) {
        Integer answer = userAnswers.get(questionId);
        for (Question q : questions) {
            if (q.getId() == questionId) {
                return answer != null && answer == q.getCorrectAnswerIndex();
            }
        }
        return false;
    }

    public int getUserAnswerIndex(int questionId) {
        return userAnswers.getOrDefault(questionId, -1);
    }

    public int getProgressPercent() {
        return (int) ((double) currentQuestionIndex / questions.size() * 100);
    }

    public String getScorePercentage() {
        return String.format("%.0f", (double) getScore() / getTotalQuestions() * 100);
    }

    public String getGrade() {
        int pct = Integer.parseInt(getScorePercentage());
        if (pct >= 90) return "A";
        if (pct >= 80) return "B";
        if (pct >= 70) return "C";
        if (pct >= 60) return "D";
        return "F";
    }

    public String getGradeMessage() {
        int pct = Integer.parseInt(getScorePercentage());
        if (pct == 100) return "Perfect Score! Incredible! 🏆";
        if (pct >= 90)  return "Outstanding work! Almost flawless! 🌟";
        if (pct >= 80)  return "Great job! You really know your stuff! 👏";
        if (pct >= 70)  return "Good effort! Keep practicing! 💪";
        if (pct >= 60)  return "Not bad! A little more study will help. 📚";
        return "Keep going — practice makes perfect! 🔄";
    }
}

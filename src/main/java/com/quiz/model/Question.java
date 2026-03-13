package com.quiz.model;

import java.util.List;

public class Question {
    private int id;
    private String text;
    private List<String> options;
    private int correctAnswerIndex;
    private String explanation;

    public Question(int id, String text, List<String> options, int correctAnswerIndex, String explanation) {
        this.id = id;
        this.text = text;
        this.options = options;
        this.correctAnswerIndex = correctAnswerIndex;
        this.explanation = explanation;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getText() { return text; }
    public List<String> getOptions() { return options; }
    public int getCorrectAnswerIndex() { return correctAnswerIndex; }
    public String getCorrectAnswer() { return options.get(correctAnswerIndex); }
    public String getExplanation() { return explanation; }
}

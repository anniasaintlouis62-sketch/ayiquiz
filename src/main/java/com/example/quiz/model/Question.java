package com.example.quiz.model;

import jakarta.persistence.*;

@Entity
@Table(name = "question")
public class Question {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String subject;
    private String level;

    @Column(length = 500)
    private String text;

    private String optionA;
    private String optionB;
    private String optionC;
    private String optionD;
    private String correctAnswer;

    public Long getId()                    { return id; }
    public void setId(Long id)             { this.id = id; }

    public String getSubject()             { return subject; }
    public void setSubject(String s)       { this.subject = s; }

    public String getLevel()               { return level; }
    public void setLevel(String l)         { this.level = l; }

    public String getText()                { return text; }
    public void setText(String t)          { this.text = t; }

    public String getOptionA()             { return optionA; }
    public void setOptionA(String a)       { this.optionA = a; }

    public String getOptionB()             { return optionB; }
    public void setOptionB(String b)       { this.optionB = b; }

    public String getOptionC()             { return optionC; }
    public void setOptionC(String c)       { this.optionC = c; }

    public String getOptionD()             { return optionD; }
    public void setOptionD(String d)       { this.optionD = d; }

    public String getCorrectAnswer()       { return correctAnswer; }
    public void setCorrectAnswer(String a) { this.correctAnswer = a; }
}

package com.example.quiz.controller;

import com.example.quiz.model.Question;
import com.example.quiz.service.QuizService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/quiz")
public class QuizWebController {

    private final QuizService service;

    public QuizWebController(QuizService service) {
        this.service = service;
    }

    @PostMapping("/start")
    public String startQuiz(@RequestParam String nomJoueur,
                            @RequestParam String selectedSubject,
                            @RequestParam String selectedLevel,
                            @RequestParam(defaultValue = "5")     int     nombreQuestions,
                            @RequestParam(defaultValue = "false") boolean avecMinuterie,
                            HttpServletRequest request,
                            Model model) {

        HttpSession old = request.getSession(false);
        if (old != null) old.invalidate();
        HttpSession session = request.getSession(true);

        String subject = selectedSubject.toLowerCase();
        String level   = selectedLevel.toLowerCase();
        List<Question> questions = service.getQuestions(subject, level, nombreQuestions);

        session.setAttribute("questions",     questions);
        session.setAttribute("nomJoueur",     nomJoueur);
        session.setAttribute("subject",       subject);
        session.setAttribute("level",         level);
        session.setAttribute("score",         0);
        session.setAttribute("index",         0);
        session.setAttribute("total",         questions.size());
        session.setAttribute("avecMinuterie", avecMinuterie);
        session.setAttribute("startTime",     System.currentTimeMillis());

        return afficherQuestion(session, model);
    }

    @GetMapping("/finish")
    public String finish(HttpSession session, Model model) {
        int    score     = (int)  session.getAttribute("score");
        int    total     = (int)  session.getAttribute("total");
        long   startTime = (long) session.getAttribute("startTime");
        long   duree     = (System.currentTimeMillis() - startTime) / 1000;
        double pct       = total > 0 ? (double) score / total * 100 : 0;

        String appreciation;
        if      (pct >= 90) appreciation = "Excellent ! 🏆";
        else if (pct >= 75) appreciation = "Très bien ! 🌟";
        else if (pct >= 60) appreciation = "Bien ! 👍";
        else if (pct >= 40) appreciation = "Passable 📚";
        else                appreciation = "À revoir 💪";

        model.addAttribute("nomJoueur",     session.getAttribute("nomJoueur"));
        model.addAttribute("score",         score);
        model.addAttribute("total",         total);
        model.addAttribute("pourcentage",   Math.round(pct));
        model.addAttribute("appreciation",  appreciation);
        model.addAttribute("duree",         duree);
        model.addAttribute("avecMinuterie", session.getAttribute("avecMinuterie"));

        return "final-score";
    }

    @GetMapping("/reset")
    public String reset(HttpServletRequest request) {
        HttpSession s = request.getSession(false);
        if (s != null) s.invalidate();
        return "redirect:/";
    }

    @GetMapping("/next")
    public String next(HttpSession session, Model model) {
        int index = (int) session.getAttribute("index") + 1;
        int total = (int) session.getAttribute("total");
        if (index >= total) return "redirect:/quiz/finish";
        session.setAttribute("index", index);
        return afficherQuestion(session, model);
    }

    @PostMapping("/check/{id}")
    public String check(@PathVariable Long id,
                        @RequestParam String answer,
                        HttpSession session,
                        Model model) {

        boolean correct = service.checkAnswer(id, answer);
        int score = (int) session.getAttribute("score");
        if (correct) { score++; session.setAttribute("score", score); }

        int index = (int) session.getAttribute("index");
        int total = (int) session.getAttribute("total");

        model.addAttribute("correct",          correct);
        model.addAttribute("score",            score);
        model.addAttribute("total",            total);
        model.addAttribute("nomJoueur",        session.getAttribute("nomJoueur"));
        model.addAttribute("avecMinuterie",    session.getAttribute("avecMinuterie"));
        model.addAttribute("derniereQuestion", index + 1 >= total);

        return "result";
    }

    @SuppressWarnings("unchecked")
    private String afficherQuestion(HttpSession session, Model model) {
        List<Question> questions = (List<Question>) session.getAttribute("questions");
        int index = (int) session.getAttribute("index");
        int total = (int) session.getAttribute("total");

        if (questions == null || questions.isEmpty() || index >= questions.size()) {
            return "redirect:/quiz/finish";
        }

        Question q = questions.get(index);

        model.addAttribute("question",      q);
        model.addAttribute("numero",        index + 1);
        model.addAttribute("total",         total);
        model.addAttribute("score",         session.getAttribute("score"));
        model.addAttribute("subject",       session.getAttribute("subject"));
        model.addAttribute("level",         session.getAttribute("level"));
        model.addAttribute("nomJoueur",     session.getAttribute("nomJoueur"));
        model.addAttribute("avecMinuterie", session.getAttribute("avecMinuterie"));

        return "quiz";
    }
}
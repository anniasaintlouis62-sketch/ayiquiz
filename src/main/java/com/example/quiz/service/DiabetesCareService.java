package com.example.quiz.service;

import com.example.quiz.model.ActivityEntry;
import com.example.quiz.model.GlucoseEntry;
import com.example.quiz.model.GlucoseSummary;
import com.example.quiz.model.MealEntry;
import com.example.quiz.model.TreatmentEntry;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HexFormat;
import java.util.List;

@Service
public class DiabetesCareService {

    private final List<GlucoseEntry> glucoseEntries = new ArrayList<>();
    private final List<MealEntry> mealEntries = new ArrayList<>();
    private final List<ActivityEntry> activityEntries = new ArrayList<>();
    private final List<TreatmentEntry> treatmentEntries = new ArrayList<>();

    public synchronized GlucoseEntry addGlucoseEntry(int valueMgDl, String note) {
        String alert = computeAlert(valueMgDl);
        GlucoseEntry entry = new GlucoseEntry(LocalDateTime.now(), valueMgDl, note, alert);
        glucoseEntries.add(entry);
        glucoseEntries.sort(Comparator.comparing(GlucoseEntry::getTimestamp).reversed());
        return entry;
    }

    public synchronized void addMealEntry(String mealType, String description, String diabetesType) {
        mealEntries.add(new MealEntry(LocalDate.now(), mealType, description, diabetesType));
        mealEntries.sort(Comparator.comparing(MealEntry::getDate).reversed());
    }

    public synchronized String addActivityEntry(String activity, int durationMinutes, int currentGlucose) {
        String advice = getExerciseAdvice(currentGlucose);
        activityEntries.add(new ActivityEntry(LocalDate.now(), activity, durationMinutes, advice));
        activityEntries.sort(Comparator.comparing(ActivityEntry::getDate).reversed());
        return advice;
    }

    public synchronized void addTreatmentEntry(String treatmentName, String dose, String reminderTime) {
        treatmentEntries.add(new TreatmentEntry(LocalDateTime.now(), treatmentName, dose, reminderTime));
        treatmentEntries.sort(Comparator.comparing(TreatmentEntry::getTimestamp).reversed());
    }

    public synchronized List<GlucoseEntry> getGlucoseEntries() {
        return new ArrayList<>(glucoseEntries);
    }

    public synchronized List<MealEntry> getMealEntries() {
        return new ArrayList<>(mealEntries);
    }

    public synchronized List<ActivityEntry> getActivityEntries() {
        return new ArrayList<>(activityEntries);
    }

    public synchronized List<TreatmentEntry> getTreatmentEntries() {
        return new ArrayList<>(treatmentEntries);
    }

    public synchronized GlucoseSummary buildGlucoseSummary() {
        if (glucoseEntries.isEmpty()) {
            return new GlucoseSummary(0, 0, 0, "Aucune donnee");
        }

        int min = glucoseEntries.stream().mapToInt(GlucoseEntry::getValueMgDl).min().orElse(0);
        int max = glucoseEntries.stream().mapToInt(GlucoseEntry::getValueMgDl).max().orElse(0);
        double avg = glucoseEntries.stream().mapToInt(GlucoseEntry::getValueMgDl).average().orElse(0);

        String trend = "Stable";
        if (glucoseEntries.size() >= 2) {
            int current = glucoseEntries.get(0).getValueMgDl();
            int previous = glucoseEntries.get(1).getValueMgDl();
            if (current > previous + 10) {
                trend = "Hausse";
            } else if (current < previous - 10) {
                trend = "Baisse";
            }
        }

        return new GlucoseSummary(min, max, avg, trend);
    }

    public List<String> getMealSuggestions(String diabetesType) {
        if ("TYPE_1".equalsIgnoreCase(diabetesType)) {
            return List.of(
                    "Petit-dejeuner: flocons d'avoine + yaourt nature + fruits rouges.",
                    "Dejeuner: quinoa, legumes verts, poulet grille, huile d'olive.",
                    "Diner: poisson vapeur, salade mixte, petite portion de patate douce."
            );
        }
        return List.of(
                "Petit-dejeuner: omelette aux legumes + pain complet.",
                "Dejeuner: haricots, legumes sautes, poisson grille.",
                "Diner: soupe de legumes + salade + proteine maigre."
        );
    }

    public List<String> getSpikeReductionTips() {
        return List.of(
                "Associer glucides + fibres + proteines pour ralentir l'absorption.",
                "Marcher 10 a 15 minutes apres les repas.",
                "Eviter les boissons sucrees et portions trop riches en amidon.",
                "Preferer des collations a index glycemique bas."
        );
    }

    public List<String> getEducationModules() {
        return List.of(
                "Comprendre la difference entre diabete type 1 et type 2.",
                "Comment interpreter une mesure glycemique au quotidien.",
                "Prevention des hypoglycemies et hyperglycemies.",
                "Conseils nutritionnels pour stabiliser la glycémie."
        );
    }

    public List<String> getSuggestedDoctors() {
        return List.of(
                "Dr Marie Pierre - Endocrinologue - Port-au-Prince - +509 31 00 00 01",
                "Dr Jean Louis - Diabetologue - Delmas - +509 31 00 00 02",
                "Dr Altagrace Fleurant - Nutritionniste - Petion-Ville - +509 31 00 00 03"
        );
    }

    public synchronized String exportConsultationData() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== EXPORT DIABETE ===\n");
        sb.append("Date export: ").append(LocalDateTime.now()).append("\n\n");

        sb.append("[Glycemie]\n");
        for (GlucoseEntry entry : glucoseEntries) {
            sb.append(entry.getTimestamp()).append(" - ")
                    .append(entry.getValueMgDl()).append(" mg/dL - ")
                    .append(entry.getAlertLevel()).append(" - ")
                    .append(entry.getNote() == null ? "" : entry.getNote())
                    .append("\n");
        }

        sb.append("\n[Repas]\n");
        for (MealEntry entry : mealEntries) {
            sb.append(entry.getDate()).append(" - ")
                    .append(entry.getMealType()).append(" - ")
                    .append(entry.getDescription()).append(" - ")
                    .append(entry.getDiabetesType()).append("\n");
        }

        sb.append("\n[Activite]\n");
        for (ActivityEntry entry : activityEntries) {
            sb.append(entry.getDate()).append(" - ")
                    .append(entry.getActivity()).append(" - ")
                    .append(entry.getDurationMinutes()).append(" min - ")
                    .append(entry.getAdvice()).append("\n");
        }

        sb.append("\n[Traitements]\n");
        for (TreatmentEntry entry : treatmentEntries) {
            sb.append(entry.getTimestamp()).append(" - ")
                    .append(entry.getTreatmentName()).append(" - ")
                    .append(entry.getDose()).append(" - rappel: ")
                    .append(entry.getReminderTime()).append("\n");
        }

        return sb.toString();
    }

    public String generateSecureTransmissionToken(String receiver) {
        String payload = receiver + "|" + LocalDateTime.now() + "|" + Math.random();
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(payload.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(hash).substring(0, 16);
        } catch (NoSuchAlgorithmException e) {
            return "transmission-unavailable";
        }
    }

    private String computeAlert(int valueMgDl) {
        if (valueMgDl < 70) {
            return "Alerte basse";
        }
        if (valueMgDl > 180) {
            return "Alerte haute";
        }
        return "Zone cible";
    }

    private String getExerciseAdvice(int glucose) {
        if (glucose < 80) {
            return "Glycemie basse: prendre une collation avant l'exercice.";
        }
        if (glucose <= 160) {
            return "Zone ideale: activite moderee recommandee.";
        }
        if (glucose <= 250) {
            return "Hydratation + effort leger. Surveiller apres 20 minutes.";
        }
        return "Glycemie elevee: reporter l'effort intense et consulter un professionnel.";
    }
}

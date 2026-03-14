package com.example.quiz;

import com.example.quiz.model.Question;
import com.example.quiz.repository.QuestionRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final QuestionRepository repository;

    public DataLoader(QuestionRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) return;

        // ANGLAIS — FACILE
        save("anglais", "What is the plural of \"child\"?", "childs", "children", "childes", "childre", "B", "facile");
        save("anglais", "Which sentence is correct?", "She don't like cats", "She doesn't like cats", "She not like cats", "She no like cats", "B", "facile");
        save("anglais", "What does \"beautiful\" mean in French?", "laid", "grand", "beau/belle", "petit", "C", "facile");
        save("anglais", "Choose the correct article: ___ apple", "a", "the", "an", "some", "C", "facile");
        save("anglais", "What is the past tense of \"go\"?", "goed", "gone", "went", "going", "C", "facile");
        save("anglais", "What does \"happy\" mean?", "triste", "en colère", "fatigué", "heureux", "D", "facile");
        save("anglais", "Which word means \"maison\" in English?", "car", "house", "tree", "book", "B", "facile");
        save("anglais", "What color is the sky?", "green", "red", "blue", "yellow", "C", "facile");
        save("anglais", "What does \"cat\" mean in French?", "chien", "chat", "lapin", "oiseau", "B", "facile");
        save("anglais", "Which is correct: \"I ___ a student\"", "is", "are", "am", "be", "C", "facile");
        save("anglais", "What does \"big\" mean?", "petit", "grand", "rapide", "lent", "B", "facile");
        save("anglais", "What is the opposite of \"hot\"?", "warm", "cold", "cool", "mild", "B", "facile");
        save("anglais", "How do you say \"merci\" in English?", "please", "sorry", "thank you", "hello", "C", "facile");
        save("anglais", "What does \"book\" mean in French?", "stylo", "cahier", "livre", "table", "C", "facile");
        save("anglais", "Which word is a verb?", "happy", "run", "blue", "fast", "B", "facile");
        save("anglais", "What is the plural of \"mouse\"?", "mouses", "mouse", "mice", "mices", "C", "facile");
        save("anglais", "What does \"water\" mean?", "feu", "air", "terre", "eau", "D", "facile");
        save("anglais", "Which is a day of the week?", "January", "Monday", "Summer", "Morning", "B", "facile");
        save("anglais", "What does \"small\" mean?", "grand", "petit", "lourd", "léger", "B", "facile");
        save("anglais", "How do you say \"bonjour\" in English?", "Goodbye", "Please", "Hello", "Sorry", "C", "facile");

        // ANGLAIS — MOYEN
        save("anglais", "Which tense is: \"I have been studying for 3 hours\"?", "Present Simple", "Past Perfect", "Present Perfect Continuous", "Past Continuous", "C", "moyen");
        save("anglais", "Fill in: \"If I ___ rich, I would travel the world\"", "am", "was", "were", "be", "C", "moyen");
        save("anglais", "Which word is a synonym of \"intelligent\"?", "foolish", "clever", "lazy", "rude", "B", "moyen");
        save("anglais", "What does \"It's raining cats and dogs\" mean?", "Il fait beau", "Il neige", "Il pleut très fort", "Les animaux se baignent", "C", "moyen");
        save("anglais", "Choose the correct preposition: \"She is good ___ mathematics\"", "in", "on", "at", "for", "C", "moyen");
        save("anglais", "What is the passive voice of \"She writes a letter\"?", "A letter writes she", "A letter is written by her", "A letter was written by her", "A letter has been written", "B", "moyen");
        save("anglais", "Which word is an antonym of \"ancient\"?", "old", "modern", "historic", "aged", "B", "moyen");
        save("anglais", "What does \"although\" mean?", "parce que", "donc", "bien que", "si", "C", "moyen");
        save("anglais", "Which form is correct: \"He ___ to school every day\"", "go", "goes", "going", "gone", "B", "moyen");
        save("anglais", "What is the comparative of \"good\"?", "gooder", "more good", "better", "best", "C", "moyen");
        save("anglais", "Choose the right word: \"I ___ never been to Paris\"", "have", "has", "had", "did", "A", "moyen");
        save("anglais", "What does \"however\" mean?", "donc", "cependant", "parce que", "si", "B", "moyen");
        save("anglais", "Which sentence is in the future tense?", "She ran fast", "She runs fast", "She will run fast", "She has run fast", "C", "moyen");
        save("anglais", "What is the superlative of \"bad\"?", "worse", "more bad", "baddest", "worst", "D", "moyen");
        save("anglais", "\"Despite\" is followed by?", "a verb", "a noun/gerund", "an adjective", "a clause", "B", "moyen");
        save("anglais", "What does \"therefore\" mean?", "cependant", "par conséquent", "bien que", "car", "B", "moyen");
        save("anglais", "Which is the correct question tag: \"She is happy, ___\"?", "isn't she", "doesn't she", "wasn't she", "is she", "A", "moyen");
        save("anglais", "What does \"throughout\" mean?", "dehors", "partout dans / pendant", "autour", "entre", "B", "moyen");
        save("anglais", "Which word completes: \"I wish I ___ fly\"", "can", "could", "will", "shall", "B", "moyen");
        save("anglais", "What is the noun form of \"decide\"?", "decisive", "decided", "decision", "decidedly", "C", "moyen");

        // ANGLAIS — DIFFICILE
        save("anglais", "What is the subjunctive in: \"I suggest that he ___ present\"?", "is", "was", "be", "being", "C", "difficile");
        save("anglais", "\"The wind whispered\" — which literary device is used?", "Metaphor", "Simile", "Personification", "Alliteration", "C", "difficile");
        save("anglais", "Passive of \"They will announce the results\"?", "The results will be announced", "The results are announced", "The results will have been announced", "The results would be announced", "A", "difficile");
        save("anglais", "Which sentence uses the gerund correctly?", "I enjoy to swim", "I enjoy swimming", "I enjoy swim", "I enjoy swam", "B", "difficile");
        save("anglais", "What does \"ephemeral\" mean?", "eternal", "lasting only a short time", "very important", "extremely large", "B", "difficile");
        save("anglais", "Which is the correct inversion: formal conditional?", "If he would come", "Should he come", "Would he come", "He should come", "B", "difficile");
        save("anglais", "What does \"sycophant\" mean?", "a leader", "a flatterer", "a critic", "a scholar", "B", "difficile");
        save("anglais", "\"Whom did you speak to?\" — why \"whom\" not \"who\"?", "Subject pronoun", "Object pronoun", "Possessive", "Reflexive", "B", "difficile");
        save("anglais", "What is the past perfect of \"begin\"?", "had begin", "had began", "had begun", "had beginned", "C", "difficile");
        save("anglais", "Which word means \"ambiguous\"?", "clear", "open to interpretation", "definitive", "obvious", "B", "difficile");
        save("anglais", "What literary device is: \"Peter Piper picked a peck\"?", "Assonance", "Alliteration", "Metaphor", "Onomatopoeia", "B", "difficile");
        save("anglais", "\"Hardly had she left ___ it started raining\"", "than", "then", "when", "while", "C", "difficile");
        save("anglais", "What does \"laconic\" mean?", "verbose", "using few words", "emotional", "confused", "B", "difficile");
        save("anglais", "Which tense: \"By 2030, she will ___ for 10 years\"", "work", "be working", "have worked", "have been working", "C", "difficile");
        save("anglais", "What does \"ubiquitous\" mean?", "rare", "present everywhere", "invisible", "ancient", "B", "difficile");
        save("anglais", "\"No sooner had he arrived ___ she left\"", "when", "than", "then", "that", "B", "difficile");
        save("anglais", "What does \"perspicacious\" mean?", "confused", "having keen insight", "overly emotional", "very slow", "B", "difficile");
        save("anglais", "Which is correct: \"___ the rain, we enjoyed the trip\"", "Despite of", "In spite", "Despite", "Although", "C", "difficile");
        save("anglais", "What does \"penultimate\" mean?", "the last", "the second to last", "the best", "the worst", "B", "difficile");
        save("anglais", "What is a \"zeugma\"?", "A rhyme scheme", "One word governing two different words", "A type of metaphor", "A form of irony", "B", "difficile");

        // MATHEMATIQUES — FACILE
        save("mathematiques", "Combien font 7 × 8 ?", "54", "56", "58", "64", "B", "facile");
        save("mathematiques", "Quel est le carré de 9 ?", "18", "72", "81", "90", "C", "facile");
        save("mathematiques", "Valeur de π arrondie à 2 décimales ?", "3.12", "3.14", "3.16", "3.18", "B", "facile");
        save("mathematiques", "Combien font 15% de 200 ?", "25", "30", "35", "40", "B", "facile");
        save("mathematiques", "Si x + 5 = 12, alors x vaut ?", "5", "6", "7", "8", "C", "facile");
        save("mathematiques", "Résultat de 144 ÷ 12 ?", "10", "11", "12", "13", "C", "facile");
        save("mathematiques", "Combien de côtés dans un hexagone ?", "4", "5", "6", "7", "C", "facile");
        save("mathematiques", "Combien font 25 + 37 ?", "52", "61", "62", "72", "C", "facile");
        save("mathematiques", "Quel est le double de 48 ?", "86", "96", "106", "84", "B", "facile");
        save("mathematiques", "Combien font 9² - 1 ?", "79", "80", "81", "82", "B", "facile");
        save("mathematiques", "Quel est le résultat de 3³ ?", "9", "18", "27", "81", "C", "facile");
        save("mathematiques", "Combien font 1000 ÷ 25 ?", "30", "40", "50", "60", "B", "facile");
        save("mathematiques", "Périmètre d'un carré de côté 5 ?", "15", "20", "25", "10", "B", "facile");
        save("mathematiques", "Combien font 12 × 12 ?", "124", "134", "144", "154", "C", "facile");
        save("mathematiques", "Quel est 50% de 80 ?", "30", "35", "40", "45", "C", "facile");
        save("mathematiques", "Combien font 17 + 28 ?", "44", "45", "46", "47", "B", "facile");
        save("mathematiques", "Quel est le cube de 2 ?", "4", "6", "8", "16", "C", "facile");
        save("mathematiques", "Combien de degrés dans un triangle ?", "90", "180", "270", "360", "B", "facile");
        save("mathematiques", "Quel est le résultat de 7! / 6! ?", "6", "7", "8", "42", "B", "facile");
        save("mathematiques", "Combien font 3/4 + 1/4 ?", "2/4", "3/8", "1", "4/4", "C", "facile");

        // MATHEMATIQUES — MOYEN
        save("mathematiques", "Solution de 2x² - 8 = 0 ?", "x = ±2", "x = ±4", "x = 2", "x = 4", "A", "moyen");
        save("mathematiques", "Périmètre d'un cercle de rayon 5 cm ?", "15.7 cm", "31.4 cm", "78.5 cm", "25 cm", "B", "moyen");
        save("mathematiques", "Simplifiez la fraction 24/36", "1/2", "2/3", "3/4", "4/5", "B", "moyen");
        save("mathematiques", "Dérivée de f(x) = 3x² + 2x ?", "6x", "6x + 2", "3x + 2", "6x²", "B", "moyen");
        save("mathematiques", "Triangle rectangle côtés 3 et 4 : hypoténuse ?", "5", "6", "7", "√7", "A", "moyen");
        save("mathematiques", "PGCD de 48 et 36 ?", "6", "8", "12", "18", "C", "moyen");
        save("mathematiques", "Combien vaut log₁₀(1000) ?", "2", "3", "4", "10", "B", "moyen");
        save("mathematiques", "Résoudre : 3x - 7 = 14", "x = 5", "x = 6", "x = 7", "x = 8", "C", "moyen");
        save("mathematiques", "Aire d'un cercle de rayon 4 ?", "25.12", "50.24", "12.56", "100.48", "B", "moyen");
        save("mathematiques", "Que vaut (a+b)² ?", "a²+b²", "a²+ab+b²", "a²+2ab+b²", "2a+2b", "C", "moyen");
        save("mathematiques", "Résoudre : x² - 5x + 6 = 0", "x=1 ou x=6", "x=2 ou x=3", "x=-2 ou x=-3", "x=1 ou x=5", "B", "moyen");
        save("mathematiques", "PPCM de 4 et 6 ?", "8", "10", "12", "24", "C", "moyen");
        save("mathematiques", "Dérivée de f(x) = sin(x) ?", "-sin(x)", "cos(x)", "-cos(x)", "tan(x)", "B", "moyen");
        save("mathematiques", "Combien vaut 2^10 ?", "512", "1024", "2048", "256", "B", "moyen");
        save("mathematiques", "Aire d'un triangle base 6, hauteur 4 ?", "10", "12", "24", "48", "B", "moyen");
        save("mathematiques", "Si f(x) = 2x + 3, que vaut f(5) ?", "10", "11", "13", "16", "C", "moyen");
        save("mathematiques", "Résoudre : |x - 3| = 5", "x=2 ou x=8", "x=-2 ou x=8", "x=8", "x=-8 ou x=2", "B", "moyen");
        save("mathematiques", "Que vaut sin(30°) ?", "0", "0.5", "√2/2", "1", "B", "moyen");
        save("mathematiques", "Combien vaut 5! ?", "25", "60", "120", "720", "C", "moyen");
        save("mathematiques", "Pente d'une droite passant par (0,0) et (3,6) ?", "1", "2", "3", "6", "B", "moyen");

        // MATHEMATIQUES — DIFFICILE
        save("mathematiques", "Limite de (sin x)/x quand x → 0 ?", "0", "1", "∞", "indéterminée", "B", "difficile");
        save("mathematiques", "Intégrale de ∫ eˣ dx ?", "xeˣ", "eˣ + C", "e^(x+1)", "ln(x) + C", "B", "difficile");
        save("mathematiques", "Solutions de z² + z + 1 = 0 dans ℂ ?", "0", "1", "2", "3", "C", "difficile");
        save("mathematiques", "Somme des angles d'un polygone à 7 côtés ?", "720°", "900°", "1080°", "540°", "B", "difficile");
        save("mathematiques", "Si f(x) = ln(x), quelle est f'(x) ?", "ln(x)/x", "1/x", "x", "e^x", "B", "difficile");
        save("mathematiques", "Que vaut ∫₀¹ x² dx ?", "1/4", "1/3", "1/2", "1", "B", "difficile");
        save("mathematiques", "Que vaut lim(x→∞) (1 + 1/x)^x ?", "1", "e", "∞", "0", "B", "difficile");
        save("mathematiques", "Dérivée de f(x) = x·ln(x) ?", "ln(x)", "1 + ln(x)", "1/x", "x/ln(x)", "B", "difficile");
        save("mathematiques", "Nombre de solutions de sin(x) = 2 ?", "0", "1", "2", "∞", "A", "difficile");
        save("mathematiques", "Que vaut det([[1,2],[3,4]]) ?", "2", "-2", "10", "-10", "B", "difficile");
        save("mathematiques", "Série harmonique ∑(1/n) est-elle convergente ?", "Oui", "Non", "Parfois", "On ne sait pas", "B", "difficile");
        save("mathematiques", "Que vaut cos(π) ?", "0", "1", "-1", "∞", "C", "difficile");
        save("mathematiques", "Dérivée de f(x) = tan(x) ?", "sin²(x)", "cos²(x)", "1/cos²(x)", "-1/cos²(x)", "C", "difficile");
        save("mathematiques", "Que vaut i² (nombre imaginaire) ?", "1", "-1", "i", "-i", "B", "difficile");
        save("mathematiques", "∫ cos(x) dx = ?", "sin(x) + C", "-sin(x) + C", "cos(x) + C", "tan(x) + C", "A", "difficile");
        save("mathematiques", "Que vaut log₂(64) ?", "4", "5", "6", "8", "C", "difficile");
        save("mathematiques", "Formule d'Euler : e^(iπ) = ?", "1", "-1", "i", "0", "B", "difficile");
        save("mathematiques", "Dérivée de e^(2x) ?", "e^(2x)", "2e^(2x)", "2xe^x", "e^x", "B", "difficile");
        save("mathematiques", "Que vaut arctan(1) ?", "0", "π/6", "π/4", "π/2", "C", "difficile");
        save("mathematiques", "Racines de x^4 - 1 = 0 dans ℂ ?", "1", "2", "3", "4", "D", "difficile");

        // CHIMIE — FACILE
        save("chimie", "Symbole chimique de l'eau ?", "HO", "H2O", "OH2", "H3O", "B", "facile");
        save("chimie", "Numéro atomique du carbone ?", "4", "6", "8", "12", "B", "facile");
        save("chimie", "Quel gaz produit la photosynthèse ?", "CO2", "N2", "O2", "H2", "C", "facile");
        save("chimie", "Formule du sel de table ?", "NaCl", "KCl", "MgCl2", "CaCl2", "A", "facile");
        save("chimie", "Qu'est-ce qu'un acide libère en solution ?", "Ions OH⁻", "Ions H⁺", "Atomes O", "Molécules H2", "B", "facile");
        save("chimie", "Symbole chimique de l'or ?", "Or", "Go", "Au", "Ag", "C", "facile");
        save("chimie", "Combien d'atomes d'oxygène dans CO2 ?", "1", "2", "3", "4", "B", "facile");
        save("chimie", "Symbole de l'oxygène ?", "Ox", "O2", "O", "Og", "C", "facile");
        save("chimie", "Formule du dioxyde de carbone ?", "CO", "CO2", "C2O", "C2O3", "B", "facile");
        save("chimie", "Symbole du fer ?", "Fe", "Fr", "F", "Fe2", "A", "facile");
        save("chimie", "Combien de protons a l'hydrogène ?", "0", "1", "2", "3", "B", "facile");
        save("chimie", "Gaz le plus abondant dans l'air ?", "O2", "CO2", "N2", "H2", "C", "facile");
        save("chimie", "Symbole du sodium ?", "So", "Sd", "Na", "N", "C", "facile");
        save("chimie", "Formule de l'ammoniac ?", "NH3", "NO3", "N2H", "NH4", "A", "facile");
        save("chimie", "Symbole du calcium ?", "Ca", "C", "Cl", "Cm", "A", "facile");
        save("chimie", "Combien d'atomes dans H2O ?", "2", "3", "4", "5", "B", "facile");
        save("chimie", "État de l'eau à 100°C ?", "Solide", "Liquide", "Gaz", "Plasma", "C", "facile");
        save("chimie", "Symbole du chlore ?", "Ch", "C", "Cl", "Cr", "C", "facile");
        save("chimie", "Qu'est-ce que la rouille ?", "Du fer pur", "De l'oxyde de fer", "Du carbonate de fer", "Du sulfate de fer", "B", "facile");
        save("chimie", "Symbole du potassium ?", "Po", "Pt", "K", "Ps", "C", "facile");

        // CHIMIE — MOYEN
        save("chimie", "Électrons dans la couche M (n=3) ?", "8", "10", "18", "32", "C", "moyen");
        save("chimie", "Configuration électronique du carbone (Z=6) ?", "1s²2s²2p²", "1s²2s⁴", "1s⁴2s²", "1s²2s²2p⁴", "A", "moyen");
        save("chimie", "pH d'une solution neutre à 25°C ?", "0", "7", "10", "14", "B", "moyen");
        save("chimie", "Liaison dans H2 ?", "Liaison ionique", "Liaison covalente", "Liaison hydrogène", "Liaison métallique", "B", "moyen");
        save("chimie", "Acide + base produit ?", "Un oxyde et de l'eau", "Un sel et de l'eau", "Un gaz et un sel", "Un alcool et CO2", "B", "moyen");
        save("chimie", "Masse molaire de l'eau (H2O) ?", "16 g/mol", "18 g/mol", "20 g/mol", "22 g/mol", "B", "moyen");
        save("chimie", "Liaison entre Na⁺ et Cl⁻ ?", "Liaison covalente", "Liaison hydrogène", "Liaison ionique", "Liaison métallique", "C", "moyen");
        save("chimie", "pH d'un acide fort ?", "Proche de 14", "Proche de 7", "Proche de 0", "Égal à 7", "C", "moyen");
        save("chimie", "Électrons dans la couche L (n=2) ?", "2", "4", "8", "18", "C", "moyen");
        save("chimie", "Formule de l'acide chlorhydrique ?", "HCl", "H2Cl", "NaCl", "ClH2", "A", "moyen");
        save("chimie", "Qu'est-ce que la mole ?", "6.022×10²³ particules", "1g de matière", "Un volume de gaz", "Une unité de charge", "A", "moyen");
        save("chimie", "Combustion du méthane produit ?", "CO + H2O", "CO2 + H2O", "CO2 + H2", "C + H2O", "B", "moyen");
        save("chimie", "Produit ionique de l'eau à 25°C ?", "10⁻⁷", "10⁻¹⁴", "10⁻⁷", "10⁻²¹", "B", "moyen");
        save("chimie", "Charge de l'électron ?", "+1.6×10⁻¹⁹ C", "-1.6×10⁻¹⁹ C", "0", "+1", "B", "moyen");
        save("chimie", "Formule de l'acide sulfurique ?", "H2S", "H2SO3", "H2SO4", "HSO4", "C", "moyen");
        save("chimie", "Gaz produit à l'anode lors de l'électrolyse de l'eau ?", "H2", "O2", "N2", "Cl2", "B", "moyen");
        save("chimie", "Nom de HNO3 ?", "Acide chlorhydrique", "Acide sulfurique", "Acide nitrique", "Acide acétique", "C", "moyen");
        save("chimie", "Masse molaire du CO2 ?", "28 g/mol", "40 g/mol", "44 g/mol", "32 g/mol", "C", "moyen");
        save("chimie", "Type de réaction A + B → AB ?", "Décomposition", "Combustion", "Synthèse", "Substitution", "C", "moyen");
        save("chimie", "pH d'une base forte ?", "Proche de 0", "Proche de 7", "Proche de 14", "Égal à 7", "C", "moyen");

        // CHIMIE — DIFFICILE
        save("chimie", "Hybridation du carbone dans CH4 ?", "sp", "sp²", "sp³", "sp³d", "C", "difficile");
        save("chimie", "Cathode lors de l'électrolyse de l'eau ?", "O2", "H2", "OH⁻", "H2O", "B", "difficile");
        save("chimie", "Ordre de réaction si doubler [A] double la vitesse ?", "0", "1", "2", "3", "B", "difficile");
        save("chimie", "Formule de l'acide sulfurique concentré ?", "H2SO3", "H2SO4", "H2S", "HSO4", "B", "difficile");
        save("chimie", "Que représente le nombre d'Avogadro ?", "La masse d'une mole", "Le nombre d'entités dans une mole", "La charge d'un électron", "La constante des gaz", "B", "difficile");
        save("chimie", "Hybridation du carbone dans C2H4 ?", "sp", "sp²", "sp³", "sp³d", "B", "difficile");
        save("chimie", "Constante de Faraday ?", "6.022×10²³", "96500 C/mol", "8.314 J/mol·K", "1.38×10⁻²³", "B", "difficile");
        save("chimie", "Principe de Le Chatelier ?", "Conservation de l'énergie", "Un système perturbé s'oppose à la perturbation", "Les gaz parfaits suivent PV=nRT", "La chaleur est une forme d'énergie", "B", "difficile");
        save("chimie", "Enthalpie de formation ?", "Chaleur de combustion", "Chaleur pour former 1 mole depuis les éléments", "Énergie cinétique", "Energie d'activation", "B", "difficile");
        save("chimie", "Ordre global si v = k[A][B]² ?", "1", "2", "3", "4", "C", "difficile");
        save("chimie", "Formule de l'ion permanganate ?", "MnO4⁻", "MnO4²⁻", "Mn2O4⁻", "MnO²⁻", "A", "difficile");
        save("chimie", "Constante d'équilibre Kc ?", "La vitesse de réaction", "Le rapport produits/réactifs à l'équilibre", "La température", "L'énergie libre", "B", "difficile");
        save("chimie", "Géométrie avec 2 liaisons et 2 doublets libres ?", "Linéaire", "Tétraédrique", "Angulaire", "Trigonale", "C", "difficile");
        save("chimie", "Que mesure le nombre d'oxydation ?", "La masse atomique", "La charge apparente d'un atome", "Le nombre de liaisons", "L'électronégativité", "B", "difficile");
        save("chimie", "pH + pOH à 25°C ?", "pH + pOH = 7", "pH + pOH = 14", "pH × pOH = 14", "pH - pOH = 7", "B", "difficile");
        save("chimie", "Facteur de rétention Rf en chromatographie ?", "La vitesse du solvant", "Distance soluté / distance solvant", "La polarité", "La concentration", "B", "difficile");
        save("chimie", "Un catalyseur et l'énergie d'activation ?", "Il l'augmente", "Il la diminue", "Il ne la change pas", "Il la double", "B", "difficile");
        save("chimie", "Oxydant dans Zn + CuSO4 → ZnSO4 + Cu ?", "Zn", "Cu²⁺", "SO4²⁻", "ZnSO4", "B", "difficile");
        save("chimie", "Réaction exothermique ?", "Elle absorbe de la chaleur", "Elle libère de la chaleur", "Elle n'échange pas de chaleur", "Elle produit de la lumière", "B", "difficile");
        save("chimie", "Hybridation du carbone dans le benzène ?", "sp", "sp²", "sp³", "sp³d", "B", "difficile");

        System.out.println("✅ " + repository.count() + " questions chargées !");
    }

    private void save(String subject, String text,
                      String a, String b, String c, String d,
                      String correct, String level) {
        Question q = new Question();
        q.setSubject(subject);
        q.setText(text);
        q.setOptionA(a);
        q.setOptionB(b);
        q.setOptionC(c);
        q.setOptionD(d);
        q.setCorrectAnswer(correct);
        q.setLevel(level);
        repository.save(q);
    }
}
package com.quiz.service;

import com.quiz.model.Question;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@Service
public class QuestionService {

    // =====================================================================
    //  ALL QUESTIONS STORED IN-MEMORY — no database needed!
    //  Add or edit questions right here in this List.
    // =====================================================================
    private final List<Question> questionBank = new ArrayList<>(Arrays.asList(

        new Question(1,
            "What is the capital of France?",
            Arrays.asList("London", "Berlin", "Paris", "Madrid"),
            2,
            "Paris has been the capital of France since the 10th century and is home to the iconic Eiffel Tower."),

        new Question(2,
            "Which planet is known as the Red Planet?",
            Arrays.asList("Venus", "Mars", "Jupiter", "Saturn"),
            1,
            "Mars gets its red color from iron oxide (rust) covering its surface."),

        new Question(3,
            "What is the largest ocean on Earth?",
            Arrays.asList("Atlantic Ocean", "Indian Ocean", "Arctic Ocean", "Pacific Ocean"),
            3,
            "The Pacific Ocean covers more than 30% of Earth's surface — larger than all land combined!"),

        new Question(4,
            "Who painted the Mona Lisa?",
            Arrays.asList("Vincent van Gogh", "Pablo Picasso", "Leonardo da Vinci", "Michelangelo"),
            2,
            "Leonardo da Vinci painted the Mona Lisa between 1503–1519. It now hangs in the Louvre, Paris."),

        new Question(5,
            "What is the chemical symbol for Gold?",
            Arrays.asList("Go", "Gd", "Gl", "Au"),
            3,
            "'Au' comes from the Latin word 'Aurum'. Gold is one of the oldest known elements."),

        new Question(6,
            "How many sides does a hexagon have?",
            Arrays.asList("5", "6", "7", "8"),
            1,
            "A hexagon has 6 sides. 'Hex' is Greek for six."),

        new Question(7,
            "What is the fastest land animal?",
            Arrays.asList("Lion", "Horse", "Cheetah", "Greyhound"),
            2,
            "The cheetah can reach speeds up to 120 km/h (75 mph), making it the fastest land animal."),

        new Question(8,
            "In which year did World War II end?",
            Arrays.asList("1943", "1944", "1945", "1946"),
            2,
            "WWII ended in 1945 — V-E Day (Europe) was May 8, and V-J Day (Pacific) was September 2."),

        new Question(9,
            "What is the smallest planet in our solar system?",
            Arrays.asList("Mars", "Venus", "Mercury", "Pluto"),
            2,
            "Mercury is the smallest planet in the solar system, only slightly larger than Earth's Moon."),

        new Question(10,
            "Which element has atomic number 1?",
            Arrays.asList("Helium", "Hydrogen", "Oxygen", "Carbon"),
            1,
            "Hydrogen is the lightest and most abundant element in the universe."),

        new Question(11,
            "What is the longest river in the world?",
            Arrays.asList("Amazon", "Yangtze", "Mississippi", "Nile"),
            3,
            "The Nile stretches approximately 6,650 km through northeastern Africa."),

        new Question(12,
            "Which programming language was created by James Gosling?",
            Arrays.asList("Python", "C++", "Java", "Ruby"),
            2,
            "Java was created by James Gosling at Sun Microsystems in the mid-1990s with the motto 'Write once, run anywhere'.")
    ));

    /**
     * Returns a shuffled subset of questions with re-assigned sequential IDs.
     */
    public List<Question> getRandomizedQuestions(int count) {
        List<Question> shuffled = new ArrayList<>(questionBank);
        Collections.shuffle(shuffled);
        List<Question> selected = new ArrayList<>(shuffled.subList(0, Math.min(count, shuffled.size())));
        for (int i = 0; i < selected.size(); i++) {
            selected.get(i).setId(i + 1);
        }
        return selected;
    }

    public int getTotalAvailable() {
        return questionBank.size();
    }
}

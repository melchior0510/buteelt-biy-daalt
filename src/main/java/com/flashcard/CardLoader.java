package com.flashcard;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Loads flashcards from a text file.
 *
 * <p>File format: each line is one card, question and answer separated by "|"
 * <pre>
 * What is 2+2? | 4
 * Capital of Mongolia | Ulaanbaatar
 * </pre>
 * Lines starting with "#" are treated as comments and ignored.
 * </p>
 */
public class CardLoader {

    /**
     * file path-ees carduudaa unshij, listiig butsaana
     *
     * @param filePath carduudaa unshih file-iin zam
     * @return carduudaa aguulsan list
     * @throws IOException file unshihad aldaa garval throw henegdene
     */
    public List<Card> load(String filePath) throws IOException {
        List<Card> cards = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            int lineNumber = 0;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) {
                    continue;
                }
                String[] parts = line.split("\\|", 2);
                if (parts.length != 2) {
                    System.err.println("Warning: Line " + lineNumber + " is invalid, skipping: " + line);
                    continue;
                }
                String question = parts[0].trim();
                String answer = parts[1].trim();
                if (question.isEmpty() || answer.isEmpty()) {
                    System.err.println("Warning: Line " + lineNumber + " has empty question or answer, skipping.");
                    continue;
                }
                cards.add(new Card(question, answer));
            }
        }

        return cards;
    }
}

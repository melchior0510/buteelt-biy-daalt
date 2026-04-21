package com.flashcard;

import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * FlashcardApp ni flashcard togloomiig ehluuleh, user-iin hariultuudaar carduudaa zohitsuulj, achievementuudig shalgana
 */
public class FlashcardApp {

    private final List<Card> cards;
    private final CardOrganizer organizer;
    private final int repetitions;
    private final boolean invertCards;
    private final AchievementTracker achievementTracker;
    private final Scanner scanner;

    public FlashcardApp(List<Card> cards, CardOrganizer organizer,
                        int repetitions, boolean invertCards) {
        this.cards = cards;
        this.organizer = organizer;
        this.repetitions = repetitions;
        this.invertCards = invertCards;
        this.achievementTracker = new AchievementTracker();
        this.scanner = new Scanner(System.in);
    }

    /**
     * togloomiig ehluulj, user-iin hariultuudaar carduudaa zohitsuulj, achievementuudig shalgana
     */
    public void run() {
        try {
            System.setOut(new PrintStream(System.out, true, "UTF-8"));
            System.setErr(new PrintStream(System.err, true, "UTF-8"));
        } catch (Exception e) {
            // ignore
        }
        System.out.println("=== Flashcard Study System ===");
        System.out.println("Total cards: " + cards.size());
        System.out.println("Required correct answers: " + repetitions);
        System.out.println("Type 'exit' to quit.\n");

        int[] correctCounts = new int[cards.size()];
        List<Card> remaining = new ArrayList<>(cards);

        while (!remaining.isEmpty()) {
            List<Card> organized = organizer.organize(remaining);

            if (organizer instanceof RecentMistakesFirstSorter) {
                ((RecentMistakesFirstSorter) organizer).clearMistakes();
            }

            boolean allCorrectThisRound = true;
            List<Card> toRemove = new ArrayList<>();

            for (Card card : organized) {
                String prompt = invertCards ? card.getAnswer() : card.getQuestion();
                String expectedAnswer = invertCards ? card.getQuestion() : card.getAnswer();

                System.out.println("----------------------------------");
                System.out.println("Question: " + prompt);
                System.out.print("Your answer: ");

                long startTime = System.currentTimeMillis();
                String userAnswer = scanner.nextLine().trim();
                long elapsed = System.currentTimeMillis() - startTime;

                if (userAnswer.equalsIgnoreCase("exit")) {
                    System.out.println("\nGoodbye!");
                    achievementTracker.printSummary();
                    return;
                }

                boolean correct = userAnswer.equalsIgnoreCase(expectedAnswer);
                card.recordAttempt(correct);

                if (correct) {
                    int cardIndex = cards.indexOf(card);
                    correctCounts[cardIndex]++;
                    System.out.println("Correct! (" + correctCounts[cardIndex] + "/" + repetitions + ")");
                    if (correctCounts[cardIndex] >= repetitions) {
                        toRemove.add(card);
                    }
                } else {
                    allCorrectThisRound = false;
                    System.out.println("Wrong! Correct answer: " + expectedAnswer);
                    if (organizer instanceof RecentMistakesFirstSorter) {
                        ((RecentMistakesFirstSorter) organizer).recordMistake(card);
                    }
                }

                achievementTracker.checkCardAchievements(card, elapsed, correct);
            }

            remaining.removeAll(toRemove);
            achievementTracker.checkRoundAchievements(cards, allCorrectThisRound);

            if (!remaining.isEmpty()) {
                System.out.println("\n--- Round complete. Remaining cards: " + remaining.size() + " ---\n");
            }
        }

        System.out.println("\nAll cards completed!");
        achievementTracker.printSummary();
    }
}

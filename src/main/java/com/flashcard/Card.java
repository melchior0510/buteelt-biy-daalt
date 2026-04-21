package com.flashcard;

/**
 * flashcardiin question, answer, attempts, correct attempts, consecutive correctiig hadgalna
 */
public class Card {
    private final String question;
    private final String answer;
    private int totalAttempts;
    private int correctAttempts;
    private int consecutiveCorrect;

    public Card(String question, String answer) {
        this.question = question;
        this.answer = answer;
        this.totalAttempts = 0;
        this.correctAttempts = 0;
        this.consecutiveCorrect = 0;
    }

    public String getQuestion() {
        return question;
    }

    public String getAnswer() {
        return answer;
    }

    public int getTotalAttempts() {
        return totalAttempts;
    }

    public int getCorrectAttempts() {
        return correctAttempts;
    }

    public int getConsecutiveCorrect() {
        return consecutiveCorrect;
    }

    public void recordAttempt(boolean correct) {
        totalAttempts++;
        if (correct) {
            correctAttempts++;
            consecutiveCorrect++;
        } else {
            consecutiveCorrect = 0;
        }
    }

    @Override
    public String toString() {
        return "Card{question='" + question + "', answer='" + answer + "'}";
    }
}

package com.flashcard;

import java.util.ArrayList;
import java.util.List;

public class AchievementTracker {

    private static final long SPEED_THRESHOLD_MS = 5000;
    private static final int REPEAT_THRESHOLD = 5;
    private static final int CONFIDENT_THRESHOLD = 3;

    private final List<String> earned = new ArrayList<>();

    /**
     * round duusagdsan daraa duudagdana, roundiin dund zov hariulsan esehiig shalgana
     *
     * @param cards      all cards
     * @param allCorrect ene roundiin zow hariulsan hariult 
     */
    public void checkRoundAchievements(List<Card> cards, boolean allCorrect) {
        if (allCorrect && !earned.contains("CORRECT")) {
            earned.add("CORRECT");
            System.out.println("Achievement unlocked: CORRECT - All cards answered correctly this round!");
        }
    }

    /**
     * Called after each card attempt to check card-level achievements.
     *
     * @param card        hariulsan card
     * @param timeMs      her hugtsa ashiglsan (ms)
     * @param wasCorrect  zow hariulsan eseh
     */
    public void checkCardAchievements(Card card, long timeMs, boolean wasCorrect) {
        if (wasCorrect && timeMs < SPEED_THRESHOLD_MS && !earned.contains("SPEED")) {
            earned.add("SPEED");
            System.out.println("Achievement unlocked: SPEED - Answered in under 5 seconds!");
        }

        if (card.getTotalAttempts() >= REPEAT_THRESHOLD && !earned.contains("REPEAT")) {
            earned.add("REPEAT");
            System.out.println("Achievement unlocked: REPEAT - Answered one card 5+ times!");
        }

        if (card.getCorrectAttempts() >= CONFIDENT_THRESHOLD && !earned.contains("CONFIDENT")) {
            earned.add("CONFIDENT");
            System.out.println("Achievement unlocked: CONFIDENT - Answered one card correctly 3+ times!");
        }
    }

    /**
     * achievmant listiig butsaana
     *
     * @return list of earned achievements
     */
    public List<String> getEarned() {
        return new ArrayList<>(earned);
    }

    /**
     * all earned achievementsiig hevlehed ashiglana
     */
    public void printSummary() {
        if (earned.isEmpty()) {
            System.out.println("No achievements earned this session.");
        } else {
            System.out.println("\n=== Achievements Earned ===");
            for (String a : earned) {
                System.out.println("  * " + a);
            }
        }
    }
}

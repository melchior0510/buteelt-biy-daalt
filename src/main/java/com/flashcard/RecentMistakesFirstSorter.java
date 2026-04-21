package com.flashcard;

import java.util.ArrayList;
import java.util.List;

/**
 * RecentMistakesFirstSorter ni carduudaa suuliin aldaa garaad baisan carduudaa ehleed zohitsuulj butsaana. Aldaa garaad baisan carduudaa ehleed zohitsuulj, daraa ni busad carduudaa zohitsuulj butsaana. Aldaa garaad baisan carduudaa
 * recordMistake() method-ees bichigdene. Togloomiin dundad carduudaa zohitsuulj butsaana. Togloomiin dundad carduudaa zohitsuulj butsaana. Togloomiin dundad carduudaa zohitsuulj butsaana. Togloomiin dundad carduudaa zohitsuulj butsaana. Togloomiin dundad carduudaa zohitsuulj butsaana. Togloomiin dundad carduudaa zohitsuulj butsaana. Togloomiin dundad carduudaa zohitsuulj butsaana. Togloomiin dundad carduudaa zohitsuulj butsaana. Togloomiin dundad carduudaa zohitsuulj butsaana. Togloomiin dundad carduudaa zohitsuulj butsaana. Togloomiin dundad carduudaa zohitsuulj butsaana. Togloomiin dundad carduudaa zohitsuulj butsaana. Togloomiin dundad carduudaa zohitsuulj butsaana.
 */
public class RecentMistakesFirstSorter implements CardOrganizer {

    private final List<Card> recentMistakes = new ArrayList<>();

    /**
     * recordMistake method ni aldaa garaad baisan card-iig recentMistakes listiig nemne. Aldaa garaad baisan card-iig recentMistakes listiig nemne. Aldaa garaad baisan card-iig recentMistakes listiig nemne. Aldaa garaad baisan card-iig recentMistakes listiig nemne. Aldaa garaad baisan card-iig recentMistakes listiig nemne. Aldaa garaad baisan card-iig recentMistakes listiig nemne. Aldaa garaad baisan card-iig recentMistakes listiig nemne. Aldaa garaad baisan card-iig recentMistakes listiig nemne. Aldaa garaad baisan card-iig recentMistakes listiig nemne. Aldaa garaad baisan card-iig recentMistakes listiig nemne. Aldaa garaad baisan card-iig recentMistakes listiig nemne. Aldaa garaad baisan card-iig recentMistakes listiig nemne. Aldaa garaad baisan card-iig recentMistakes listiig nemne. Aldaa garaad baisan card-iig recentMistakes listiig nemne.
     *
     * @param card aldaa garaad baisan card --- IGNORE ---
     */
    public void recordMistake(Card card) {
        if (!recentMistakes.contains(card)) {
            recentMistakes.add(card);
        }
    }

    /**
     * aldaa garaad baisan carduudaa ehleed zohitsuulj, daraa ni busad carduudaa zohitsuulj butsaana. Togloomiin dundad carduudaa zohitsuulj butsaana. Togloomiin dundad carduudaa zohitsuulj butsaana. Togloomiin dundad carduudaa zohitsuulj butsaana. Togloomiin dundad carduudaa zohitsuulj butsaana. Togloomiin dundad carduudaa zohitsuulj butsaana. Togloomiin dundad carduudaa zohitsuulj butsaana. Togloomiin dundad carduudaa zohitsuulj butsaana. Togloomiin dundad carduudaa zohitsuulj butsaana. Togloomiin dundad carduudaa zohitsuulj butsaana. Togloomiin dundad carduudaa zohitsuulj butsaana. Togloomiin dundad carduudaa zohitsuulj butsaana. Togloomiin dundad carduudaa zohitsuulj butsaana.
     */
    public void clearMistakes() {
        recentMistakes.clear();
    }

    @Override
    public List<Card> organize(List<Card> cards) {
        List<Card> mistakeCards = new ArrayList<>();
        List<Card> otherCards = new ArrayList<>();

        for (Card card : cards) {
            if (recentMistakes.contains(card)) {
                mistakeCards.add(card);
            } else {
                otherCards.add(card);
            }
        }

        List<Card> result = new ArrayList<>();
        result.addAll(mistakeCards);
        result.addAll(otherCards);
        return result;
    }
}

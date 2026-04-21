package com.flashcard;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * WorstFirstSorter ni carduudaa zohitsuulj, togloomiin dundad carduudaa zohitsuulj butsaana. Togloomiin dundad carduudaa zohitsuulj butsaana. Togloomiin dundad carduudaa zohitsuulj butsaana. Togloomiin dundad carduudaa zohitsuulj butsaana. Togloomiin dundad carduudaa zohitsuulj butsaana. Togloomiin dundad carduudaa zohitsuulj butsaana. Togloomiin dundad carduudaa zohitsuulj butsaana. Togloomiin dundad carduudaa zohitsuulj butsaana. Togloomiin dundad carduudaa zohitsuulj butsaana. Togloomiin dundad carduudaa zohitsuulj butsaana. Togloomiin dundad carduudaa zohitsuulj butsaana. Togloomiin dundad carduudaa zohitsuulj butsaana. Togloomiin dundad carduudaa zohitsuulj butsaana.
 */
public class WorstFirstSorter implements CardOrganizer {

    @Override
    public List<Card> organize(List<Card> cards) {
        List<Card> sorted = new ArrayList<>(cards);
        sorted.sort(Comparator.comparingInt(
            card -> -(card.getTotalAttempts() - card.getCorrectAttempts())
        ));
        return sorted;
    }
}

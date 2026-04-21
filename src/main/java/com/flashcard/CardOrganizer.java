package com.flashcard;

import java.util.List;

/**
 * carduudaa zohitsuulj, togloomiin dundad carduudaa zohitsuulj butsaana
 */
public interface CardOrganizer {
    /**
     * Organizes the given list of cards and returns them in the desired order.
     *
     * @param cards ynzlah carduudaa aguulsan list
     * @return ynzalsan carduudaa aguulsan list
     */
    List<Card> organize(List<Card> cards);
}

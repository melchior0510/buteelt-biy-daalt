package com.flashcard;

import java.io.IOException;
import java.util.List;

/**
 * Entry point for the Flashcard application.
 *
 * <p>Usage: flashcard &lt;cards-file&gt; [options]
 */
public class Main {

    private static final String HELP_TEXT =
        "Usage: flashcard <cards-file> [options]\n\n"
        + "Options:\n"
        + "  --help                     Тусламжийн мэдээлэл харуулах\n"
        + "  --order <order>            Зохион байгуулалтын төрөл (default: random)\n"
        + "                             Сонголтууд: random, worst-first, recent-mistakes-first\n"
        + "  --repetitions <num>        Нэг картыг хэдэн удаа зөв хариулахыг шаардах (default: 1)\n"
        + "  --invertCards              Картын асуулт, хариултыг сольж харуулах (default: false)\n";

    /**
     * Main method — parses arguments and launches the app.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {
        // Check for --help first (can appear anywhere)
        for (String arg : args) {
            if (arg.equals("--help")) {
                System.out.println(HELP_TEXT);
                return;
            }
        }

        if (args.length < 1) {
            System.err.println("Алдаа: cards-file заавал шаардлагатай.");
            System.err.println(HELP_TEXT);
            System.exit(1);
        }

        String cardsFile = args[0];
        String order = "random";
        int repetitions = 1;
        boolean invertCards = false;

        // Parse options
        for (int i = 1; i < args.length; i++) {
            switch (args[i]) {
                case "--order":
                    if (i + 1 >= args.length) {
                        System.err.println("Алдаа: --order сонголт утга шаардана.");
                        System.exit(1);
                    }
                    order = args[++i];
                    if (!order.equals("random")
                            && !order.equals("worst-first")
                            && !order.equals("recent-mistakes-first")) {
                        System.err.println("Алдаа: Буруу order утга: " + order);
                        System.err.println("Зөв сонголтууд: random, worst-first, recent-mistakes-first");
                        System.exit(1);
                    }
                    break;

                case "--repetitions":
                    if (i + 1 >= args.length) {
                        System.err.println("Алдаа: --repetitions сонголт утга шаардана.");
                        System.exit(1);
                    }
                    try {
                        repetitions = Integer.parseInt(args[++i]);
                        if (repetitions < 1) {
                            System.err.println("Алдаа: --repetitions 1-ээс их байх ёстой.");
                            System.exit(1);
                        }
                    } catch (NumberFormatException e) {
                        System.err.println("Алдаа: --repetitions тоо байх ёстой.");
                        System.exit(1);
                    }
                    break;

                case "--invertCards":
                    invertCards = true;
                    break;

                default:
                    System.err.println("Алдаа: Үл мэдэгдэх сонголт: " + args[i]);
                    System.err.println(HELP_TEXT);
                    System.exit(1);
            }
        }

        // Load cards
        CardLoader loader = new CardLoader();
        List<Card> cards;
        try {
            cards = loader.load(cardsFile);
        } catch (IOException e) {
            System.err.println("Алдаа: Файл унших боломжгүй: " + cardsFile);
            System.err.println(e.getMessage());
            System.exit(1);
            return;
        }

        if (cards.isEmpty()) {
            System.err.println("Алдаа: Файлд карт олдсонгүй.");
            System.exit(1);
        }

        // Choose organizer
        CardOrganizer organizer;
        switch (order) {
            case "worst-first":
                organizer = new WorstFirstSorter();
                break;
            case "recent-mistakes-first":
                organizer = new RecentMistakesFirstSorter();
                break;
            default:
                organizer = new RandomSorter();
                break;
        }

        // Run the app
        FlashcardApp app = new FlashcardApp(cards, organizer, repetitions, invertCards);
        app.run();
    }
}

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;
import java.util.Random;

/**
 * Manages the draw and discard piles for a Chance or Community Chest deck.
 *
 * Team Name: Team 1
 * Team Members: Moriancumer Hurtado, Jacob Gorham, Mubarak Alrashdi, Luis Agramonte Peralta
 *             
 * Course: CS 2430-502, Fall 2026
 * Project: Programming Project 4
 * 
 */
public class CardDeck {
    private static final String JAIL_FREE_CARD = "Get Out of Jail Free";

    private final Deque<String> drawPile = new ArrayDeque<>();
    private final List<String> discardPile = new ArrayList<>();
    private final Random random;
    private int heldJailCards;

    /**
     * Creates and shuffles a deck without modifying the original card list.
     *
     * @param initialCards the card text supplied by the card list class
     * @param random the simulation's random generator
     */
    public CardDeck(List<String> initialCards, Random random) {
        this.random = random;
        discardPile.addAll(initialCards);
        reshuffle();
    }

    /**
     * Draws the next card and discards it unless the player keeps it for Jail.
     *
     * @return the text of the drawn card
     * @throws IllegalStateException if there are no cards available to draw
     */
    public String draw() {
        if (drawPile.isEmpty()) {
            reshuffle();
        }
        if (drawPile.isEmpty()) {
            throw new IllegalStateException("No cards are available to draw.");
        }

        String card = drawPile.removeFirst();
        if (JAIL_FREE_CARD.equals(card)) {
            heldJailCards++;
        } else {
            discardPile.add(card);
        }
        return card;
    }

    /**
     * Returns a used Get Out of Jail Free card to its deck's discard pile.
     *
     * @param card the text of the card the player used
     * @throws IllegalArgumentException if the card is not Get Out of Jail Free
     * @throws IllegalStateException if this deck has no outstanding jail card
     */
    public void returnCard(String card) {
        if (!JAIL_FREE_CARD.equals(card)) {
            throw new IllegalArgumentException("Only Get Out of Jail Free cards can be returned.");
        }
        if (heldJailCards == 0) {
            throw new IllegalStateException("No Get Out of Jail Free card is held from this deck.");
        }

        heldJailCards--;
        discardPile.add(card);
    }

    // Refills the draw pile using only cards currently in the discard pile.
    private void reshuffle() {
        Collections.shuffle(discardPile, random);
        drawPile.addAll(discardPile);
        discardPile.clear();
    }
}

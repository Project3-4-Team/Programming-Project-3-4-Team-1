/*
 * Team Name: Team 1
 * Team Members: Moriancumer Hurtado, Jacob Gorham, Mubarak Alrashdi,
 *               Luis Agramonte Peralta
 * Course: CS 2430-502, Fall 2026
 * Project: Programming Project 4
 * Primary Author: Jacob Gorham
 */
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;

import org.junit.jupiter.api.Test;

/** Checks board construction, deck behavior, and both jail strategies. */
public class MonopolyTest {
    private static final String JAIL_FREE_CARD = "Get Out of Jail Free";

    /** Runs the same checks as the JUnit suite and prints a console summary. */
    public static void main(String[] args) {
        MonopolyTest tests = new MonopolyTest();
        int passed = 0;
        int total = 6;

        System.out.println("============ PROJECT 4 VERIFICATION ============");

        // Board setup and landing counts
        System.out.println("\nBoard checks");
        passed += runCheck("40 squares in order with zero landings",
                tests::createsFortySquaresInOrderWithZeroLandings);
        passed += runCheck("Boardwalk records two landings and GO stays at zero",
                tests::recordsLandingsOnlyOnTheSelectedSquare);

        // Deck reshuffling and Get Out of Jail Free card handling
        System.out.println("\nCard deck checks");
        passed += runCheck("Chance reshuffles and keeps both railroad cards",
                tests::reshufflesDiscardPileWithoutLosingDuplicateCards);
        passed += runCheck("Jail card stays out until returned",
                tests::holdsJailCardUntilReturned);

        // Run the simulator with each jail strategy using the same seed.
        System.out.println("\nSimulation checks");
        passed += runCheck("Strategy A completes 1,000 turns",
                tests::completesOneThousandTurnsWithImmediateExit);
        passed += runCheck("Strategy B completes 1,000 turns",
                tests::completesOneThousandTurnsWithTryForDoubles);

        System.out.println("\n==================== SUMMARY ====================");
        System.out.println("Passed: " + passed + "/" + total);
        System.out.println("Failed: " + (total - passed));
        System.out.println("=================================================");
        if (passed < total) {
            throw new AssertionError("Project 4 verification failed.");
        }
    }

    // Counts a successful check and lets the remaining checks run after a failure.
    private static int runCheck(String description, Runnable check) {
        try {
            check.run();
            System.out.println("PASS - " + description);
            return 1;
        } catch (AssertionError | RuntimeException failure) {
            System.out.println("FAIL - " + description + " (" + failure.getMessage() + ")");
            return 0;
        }
    }

    @Test
    void createsFortySquaresInOrderWithZeroLandings() {
        BoardSquare[] board = MonopolyBoard.createBoard();

        assertEquals(40, board.length);
        for (int index = 0; index < board.length; index++) {
            assertEquals(index, board[index].getIndex());
            assertEquals(0, board[index].getLandingCount());
        }
        assertEquals(SquareType.GO, board[0].getType());
        assertEquals(SquareType.JAIL, board[10].getType());
        assertEquals(SquareType.GO_TO_JAIL, board[30].getType());
        assertEquals("Boardwalk", board[39].getName());
    }

    @Test
    void recordsLandingsOnlyOnTheSelectedSquare() {
        BoardSquare[] board = MonopolyBoard.createBoard();

        board[39].recordLanding();
        board[39].recordLanding();

        assertEquals(2, board[39].getLandingCount());
        assertEquals(0, board[0].getLandingCount());
    }

    @Test
    void reshufflesDiscardPileWithoutLosingDuplicateCards() {
        List<String> cards = ChanceCards.getCards();
        CardDeck deck = new CardDeck(cards, new Random(2430));

        List<String> firstCycle = drawCards(deck, cards.size());
        assertSameCards(cards, firstCycle);
        assertEquals(2, Collections.frequency(firstCycle, "Advance to nearest Railroad"));

        // The player is holding the jail card, so only 15 cards can recirculate.
        List<String> expectedDiscards = new ArrayList<>(cards);
        expectedDiscards.remove(JAIL_FREE_CARD);
        assertSameCards(expectedDiscards, drawCards(deck, expectedDiscards.size()));
    }

    @Test
    void holdsJailCardUntilReturned() {
        CardDeck deck = new CardDeck(
                Arrays.asList(JAIL_FREE_CARD), new Random(2430));

        assertEquals(JAIL_FREE_CARD, deck.draw());
        assertThrows(IllegalStateException.class, deck::draw);

        deck.returnCard(JAIL_FREE_CARD);
        assertThrows(IllegalStateException.class, () -> deck.returnCard(JAIL_FREE_CARD));
        assertEquals(JAIL_FREE_CARD, deck.draw());
    }

    @Test
    void completesOneThousandTurnsWithImmediateExit() {
        checkSimulation(JailStrategy.STRATEGY_A_IMMEDIATE_EXIT);
    }

    @Test
    void completesOneThousandTurnsWithTryForDoubles() {
        checkSimulation(JailStrategy.STRATEGY_B_TRY_FOR_DOUBLES);
    }

    private List<String> drawCards(CardDeck deck, int count) {
        List<String> drawn = new ArrayList<>();
        for (int draw = 0; draw < count; draw++) {
            drawn.add(deck.draw());
        }
        return drawn;
    }

    // Compare sorted copies so the check ignores shuffle order and still counts duplicates.
    private void assertSameCards(List<String> expected, List<String> actual) {
        List<String> sortedExpected = new ArrayList<>(expected);
        List<String> sortedActual = new ArrayList<>(actual);
        Collections.sort(sortedExpected);
        Collections.sort(sortedActual);
        assertEquals(sortedExpected, sortedActual);
    }

    private void checkSimulation(JailStrategy strategy) {
        MonopolySimulation simulation = new MonopolySimulation(strategy, 2430L);
        for (int turn = 0; turn < 1_000; turn++) {
            simulation.playTurn();
        }

        BoardSquare[] board = simulation.getBoard();
        assertEquals(1_000, simulation.getTotalMoves());
        assertTrue(board[10].getLandingCount() > 0);
        assertEquals(0, board[30].getLandingCount());
    }
}

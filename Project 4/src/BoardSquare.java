/**
 * Stores a Monopoly square and counts its landings.
 *
 * Team Name: Team 1
 * Team Members: Moriancumer Hurtado, Jacob Gorham, Mubarak Alrashdi, Luis Agramonte Peralta
 *             
 * Course: CS 2430-502, Fall 2026
 * Project: Programming Project 4
 * 
 */
public class BoardSquare {
    private final int index;
    private final String name;
    private final SquareType type;
    private int landingCount;

    /**
     * Creates a square with a landing count of zero.
     *
     * @param index the square's board position (0 through 39)
     * @param name the square's display name
     * @param type the square's category
     */
    public BoardSquare(int index, String name, SquareType type) {
        this.index = index;
        this.name = name;
        this.type = type;
    }

    /** Adds one to this square's landing count. */
    public void recordLanding() {
        landingCount++;
    }

    /** Returns the square's board position. */
    public int getIndex() {
        return index;
    }

    /** Returns the square's display name. */
    public String getName() {
        return name;
    }

    /** Returns the square's category. */
    public SquareType getType() {
        return type;
    }

    /** Returns the number of recorded landings on this square. */
    public int getLandingCount() {
        return landingCount;
    }
}

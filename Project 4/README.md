# CS2430-Project 4 
## Capstone: Monopoly Simulation (Team Project)
Programming Project 4: Capstone_PLO-CS-6

# Team 1
- Moriancumer Hurtado
- Jacob Gorham
- Mubarak Alrashdi
- Luis Agramonte Peralta

# Overview
The primary goal of this project was to create a single-player Monopoly simulation that tracks landing statistics for each square of a standard 40-square board using classic 2018 rules while implementing two jail-exit strategies. This simulation was designed to answer the following questions: Which squares are landed on the most? and How do different "get out of jail" strategies affect long-run landing probabilities? The project focused solely on player movement and landing statistics, ignoring money, auctions, property purchases, and player-versus-player strategy.

To accomplish this, we used an object-oriented approach by creating distinct classes to represent the Monopoly game board (MonopolyBoard.java), card decks (CardDeck.java, ChanceCards.java, and CommunityChestCards.java), individual board squares (BoardSquare.java and SquareType.java), player strategies (JailStrategy.java), dice (Dice.java), and the simulation engine (MonopolySimulation.java).


# Class breakdown
**Main**

    Test driver for MonopolySimulation using BatchSimulator and RunSummary to run and output the simulations.


**BatchSimulator**

    Runs 10 independent simulations and collects landing counts for each after the following turn counts:
    
    n = 1,000 turns
    
    n = 10,000 turns
    
    n = 100,000 turns
    
    n = 1,000,000 turns


**RunSummary**

    Creates a summary of the top 3–5 most-landed-on squares for each strategy, 
    shows whether Strategy A and Strategy B appear to converge to the same distribution at n = 1,000,000, 
    and highlights any obvious anomalies.


**MonopolySimulation**

    Simulates the movements of a single-player game of monopoly around the board. 
    Tracks the frequencies of which squares are landed using the Two Jail-Exit Strategies.
    Uses dices, Chance cards, Community Chest cards, and doubles rules from a monopoly game (2018 Version).   



**MonopolyBoard**

    Creates a class for a 40-square monopoly board (2018 Version)  



**BoardSquare**

    Stores a Monopoly square and counts its landings.



**SquareType**

    Defines the square categories used by the Monopoly board.


**CardDeck**

    Manages the draw and discard piles for a Chance or Community Chest deck.


**ChanceCards**

    Provides a list of all Monopoly Chance Cards (2018 Version) 


**CommunityChestCards**

    Provides a list of all Monopoly Community Chest Cards (2018 Version) 

**Dice**

    Models a rolling pair of 6 sided dice using a 
    a Random generator. 


**JailStrategy**

  Defines the strategies a player can use to exit Jail in the Monopoly simulation


# Run instructions (need to update)
With all java files imported into your IDE

- Make sure all classes are within the Project 4 package
- Open class Main
- Run the main method
- This should output
  - Trial runs for strategy A and B
  - A summnery of the top 3–5 most-landed-on squares for each strategy
  - 80 total datasets (40 for Strategy A, 40 for Strategy B)

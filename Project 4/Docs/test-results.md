# Project 4 Test Results

**Team 1 · CS 2430-502 · Fall 2026**

The JUnit 5 suite ran against the Project 4 team snapshot with the new `BoardSquare`, `SquareType`, and `CardDeck` classes. Java 21 and JUnit Jupiter ran six tests. All six passed.

## Expected outputs and results

| Test method | Input or action | Expected output or state | Result |
| --- | --- | --- | --- |
| `createsFortySquaresInOrderWithZeroLandings` | Create a fresh board. | 40 squares at indices 0–39, all with zero landings. GO is at 0, Jail at 10, Go To Jail at 30, and Boardwalk at 39. | Pass |
| `recordsLandingsOnlyOnTheSelectedSquare` | Record two landings on Boardwalk. | Boardwalk has 2 landings and GO still has 0. | Pass |
| `reshufflesDiscardPileWithoutLosingDuplicateCards` | Draw all 16 Chance cards, then draw again through the reshuffled pile while holding the jail card. | The first cycle includes both nearest-railroad cards. The next cycle includes exactly the 15 ordinary cards, with both railroad copies still present. | Pass |
| `holdsJailCardUntilReturned` | Draw the only card in a one-card deck, then return it and try to return it a second time. | A draw while the card is held throws `IllegalStateException`. The second return also throws `IllegalStateException`. The returned card can then be drawn again. | Pass |
| `completesOneThousandTurnsWithImmediateExit` | Run Strategy A for 1,000 turns with seed 2430. | `getTotalMoves()` returns 1,000. Jail has at least one recorded landing and Go To Jail has zero recorded landings because movement effects resolve first. | Pass |
| `completesOneThousandTurnsWithTryForDoubles` | Run Strategy B for 1,000 turns with seed 2430. | `getTotalMoves()` returns 1,000. Jail has at least one recorded landing and Go To Jail has zero recorded landings because movement effects resolve first. | Pass |

## Running in Eclipse

Place `MonopolyCoreTest.java` in the Project 4 test source folder (the default package in the supplied snapshot). Add the JUnit 5 library to the project's Java build path. Right-click `MonopolyCoreTest.java` and select **Run As → JUnit Test**. The JUnit view should show six passes.

The simulator tests are smoke tests for both strategies. They verify that the turn loop and landing collection work together. The existing simulator can record more than one landing during a turn with doubles, so the suite leaves the relationship between total landings and total turns unasserted.

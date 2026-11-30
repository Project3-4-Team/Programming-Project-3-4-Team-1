# 1. Project Overview

Project Name: Programming Project 4: Capstone_PLO-CS-6

Project Goal: To build a simulation of the classic Monopoly board game (2018 U.S. rules, standard version), 
generate high-quality data from a large number of simulated turns, 
and present a report interpreting those results. 
Specifically, the simulation is designed to answer probability questions such as:

    • Which squares are landed on the most?

    • How do different "get out of jail" strategies affect long-run landing probabilities?

Target Audience / Users: students not currently taking CS 2430

# 2. In-Scope (What the Project Will Do)


  ## Part 1 – Board and Data Structures
  
  ### Define the 40 Monopoly squares in order (index 0–39). Create data structures to:
  Track the total number of moves made.
         
  Store the name/type of each square (GO, Property, Chance, Community Chest, Jail, Go to Jail, Railroad, Utility, etc.).   
        
  Track how many times the simulation lands on each square.
         
  Represent Chance and Community Chest decks as shuffled collections with a discard pile and reshuffle when empty.
        
  
  ## Part 2 – Turn Engine and Movement Rules
  ### Implement a function/method that simulates one complete player turn under classic rules (without money). This must include:
  Rolling two dice and moving forward that many spaces.
  
  Tracking consecutive doubles; on the third consecutive double in a single turn, send the player to Jail.
  
  Resolving Chance/Community Chest cards, including cards that move the player to specific squares or to Jail.
  
  Resolving the “Go to Jail” square.
  
  Incrementing the landing counter for the square you end on (after all movement effects are resolved).

  ## Part 3 – Two Jail-Exit Strategies
  ### Implement both strategies. Your program should be able to run all simulations for Strategy A, then all simulations for Strategy B.
  
  #### Strategy A (Immediate Exit): 
  If you have a Get Out of Jail Free card, use it immediately. Otherwise, assume you paid the $50 and leave Jail immediately on your next turn.
 
  #### Strategy B (Try for Doubles): 
  If you have a Get Out of Jail Free card, use it immediately. 
  Otherwise, attempt to roll doubles for up to 3 turns; 
  if unsuccessful after 3 attempts, assume you paid the $50 and leave Jail on the 4th turn.

  ### Track and reuse Get Out of Jail Free cards as the rules require.
  
  ## Part 4 – Batch Simulation and Data Collection
  ### For each strategy (A and B), run 10 independent simulations. For each simulation, collect landing counts after the following numbers of turns:
  n = 1,000 turns
  
  n = 10,000 turns
  
  n = 100,000 turns
  
  n = 1,000,000 turns

  ### For each of those n values, output:
  The raw landing count for each of the 40 squares.
  
  The percentage (count / n) for each square.

  Because 10 simulations will be run across 4 values of n for 2 strategies, the experiment will produce 80 total datasets (40 for Strategy A and 40 for Strategy B). While these datasets will not all need to be pasted in full into the report, they will be generated, saved, and summarized to answer the questions in Section 8.

  
  
  ## Part 5 – Comparative Output / Run Summary
  ### Add a final output section that is easy to copy into your report. It should identify:
  
  Which squares consistently appear in the top 3–5 most-landed-on squares for each strategy.
  
  Whether Strategy A and Strategy B appear to converge to the same distribution at n = 1,000,000.
  
  Any obvious anomalies (e.g., stuck in Jail, card loops, unexpected non-convergence).
  
  

  ## Team Report
  This project culminates in a formal, team-authored written report spanning three to six pages, excluding tables and appendices. 
  Rather than relying solely on bulleted lists, the report presents all information in complete sentences and well-structured paragraphs using a professional tone. 
  To ensure accessibility, the document is written specifically for an audience of students who are not currently enrolled in the course.
  
  ### Title Block  
  Team name; team members; course (CS 2430); semester; project title.
  
  ### Introduction  
  State the main question: “Which Monopoly squares are landed on the most, and does the jail strategy matter?” Explain why simulation is appropriate.
  
  ### Methods / Approach
  Describe how you represented the board, decks, and player state.
  
  Describe both jail strategies and where they differ in code.
  
  Explain how you ensured deck behavior (shuffle, discard, reshuffle) matches your chosen interpretation of the rules.
  
  Mention language, tools, and any libraries used.
  
  ### Results
  Show sample tables for at least one run of Strategy A and one run of Strategy B.
  
  Highlight the top landed-on squares for large n (100,000 and 1,000,000).
  
  Note whether your runs appeared to converge and how you judged that.
  
  ### Discussion / Analysis
  Compare Strategy A vs. Strategy B results.
  
  Discuss the effect of larger n in reducing fluctuation (Law of Large Numbers concept).
  
  Explain any meaningful differences you saw between runs (if any).
  
  Briefly comment on what might change if multiple players were simulated.
  
  ### Conclusion
  Summarize what you learned about simulation and empirical probability.
  
  ### Summary of Work Done / Lessons Learned 
  Short reflective paragraph on what worked, what didn’t, and where you had to simplify.
  
  ### Sources
  Cite any external references (rules, card lists, published distributions, etc.).
      
      
  ## Screencast
  
  ### Record a screen-capture video, with narration (voice or captions), that shows and describes:
   
  The project structure (including /docs, README, and key source files).
       
  The simulation engine design at a high level (board, decks, turns, jail handling).
      
  A run demonstration showing at least one strategy producing output for all required n values.
       
  Where the data is saved (or how it is printed) so results can be validated.
     
  Each team member must participate (voice or captions) and explain their contribution (what they owned and how to find it in the zip/repo).
        
Maximum length: 10 minutes.

# 4. Out-of-Scope (What the Project Will NOT Do)
This project will focus exclusively on board movement, 
Chance and Community Chest card behaviors, and jail rules, while excluding money tracking, property purchases, rent payments, 
and player-versus-player strategy from the original Monopoly game.
# 5. Deliverables

## Team code:
### cs2430_teamname_p4.zip — required; 
exported from your repository; 
  includes code + /docs + README + CONTRIBUTIONS.md + any supporting data files needed for validation.

## Team report
### cs2430_teamname_p4_Report.pdf (or .docx) — required; 
processed by Canvas plagiarism/AI review. Do not place the report inside the .zip.
              

## Team screencast video (≤ 10 minutes)
###  upload a video file or paste an accessible URL in your submission comments — required.

# 6. Constraints

      Resource Constraints: Team size: 4
      Timeline Constraints: 
            Weekly Report 1 
                  Due Nov 22 at 11:59pm
            Weekly Report 2
                  Due Nov 29 at 11:59pm
            Checkpoint
                  Due Nov 29 at 11:59pm
            Weekly Report 3
                  Due Dec 06 at 11:59pm
            Peer Review
                  Due Dec 06 at 11:59pm
            Programming Project 4: Capstone_PLO-CS-6
                  Due Dec 06 at 11:59pm
      Language: Java
      Libraries/Frameworks: JUnit 5 for testing
      Environment: [e.g., IntelliJ IDEA or Eclipse, running on Windows/macOS/Linux]

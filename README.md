Pawn Path

A console based java chess opening and endgame trainer built with pure java xPP and no external libraries nor frameworks.

Try it live:
[#link](https://onlinegdb.com/YZBVzsXWeN)

Features:

-Free play: Play moves on an 8x8 ASCII board with full move legality, check, checkmate, pawn promotion anndddd move history.

-Opening step through: Step through 8 classic openings move by move with short beginner hints:
    Italian Game
    Ruy Lopez
    Queen's Gambit
    London System
    Sicilian Defense
    French Defense
    Caro-Kann
    Dutch Defense

-Opening Quiz: Test your memory on book moves (hints are optional) live accuracy tracking AND auto scoring.

-Endgame drills: Practice 6 classic endgame positions:
    Ladder Mate
    King + Queen vs King
    Opposition
    Hold the Draw
    Back-Rank Mate
    Promotion Race

-Persistent stats: Saves your name, quiz right/wrong counts, accuracy percentage, streak and puzzles solved to a txt file named stats (stats.txt).


Run Locally:

1.Clone the repository
2.Compile all Java files
3. Run the program (Main.java)

or with the .jar release

java -jar PawnPath.jar


Project Structure

chess-project/
Main.java #Main menu
PracticeMenu.java #interactive modes
ChessBoard.java  #the grid, ascii rendering, legality and check/mate detection
Square.java #coordinate helper
ChessPiece.java #abstract parent class for all pieces
Pawn.java #pawn movement and capture rules
Rook.java #rook movement rules (SACRIFICE THE ROOOOK)
Knight.java #knight movement rules (L-SHape)
Bishop.java #bishop movement rules (diagonal)
Queen.java #all movement of queen
King.java #one square movement rules
OpeningLine.java #model for a single opening line and hints
OpeningBook.java #catalog of 8 hardcoded openings
EndgamePuzzle.java #model for a custom endgame setup and solution
EndgameBank.java #bank of 6 endgame drills
PlayerStats.java #file backed stats saved to stats.txt
README.md #what youre reading rn (project documentation)
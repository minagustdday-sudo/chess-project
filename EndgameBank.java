public class EndgameBank {
    private EndgamePuzzle[] puzzles={
        new EndgamePuzzle("Ladder Mate","Mate in 3: let the rooks take turns checking","white King e1, white Rook a5, white Rook h1, black King d6","h1h6 d6c7 a5a7 c7d8 h6h8"),
        new EndgamePuzzle("King + Queen vs King","Mate in 1: your king supports the queen","white King f6, white Queen a7, black King h8","a7g7"),
        new EndgamePuzzle("Opposition","Take the direct opposition with your king","white King e4, white Pawn e2, black King e7","e4e5"),
        new EndgamePuzzle("Hold the Draw","You are defending. reach stalemate","white King e2, black King e4, black Pawn e3","e2e1 e4d3 e1d1 e3e2 d1e1 d3e3"),
        new EndgamePuzzle("Back-Rank Mate","Mate in 1","white King g1, white Rook e1, black King g8, black Pawn f7, black Pawn g7, black Pawn h7","e1e8"),
        new EndgamePuzzle("Promotion race","Queen your pawn first","white King a2, white Pawn b6, black King h5, black Pawn g3","b6b7 g3g2 b7b8")
    };

public int size(){
    return puzzles.length;
}

public EndgamePuzzle get(int index){
    return puzzles[index];
    }

}

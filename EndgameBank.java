public class EndgameBank {
    private EndgamePuzzle[] puzzles={
        new EndgamePuzzle("Ladder Mate", "Mate in 3: let the rooks take turns checking","white King e1, white rook a5, white rook h1, back King d6", "h1h6 d6c7 a5a7 c7d8 h6h8"),
        new EndgamePuzzle("King + Queen vs King", "Mate in 1: your king supports the queen", "white King f6, white queen a7, black king h8", "a7g7"),
        new EndgamePuzzle("Opposition", "Take the direct opposition with your king", "white King e4, white pawn e2, black king e7", "e4e5"),
        new EndgamePuzzle("Hold the Draw", "You are defending. reach stalemate", "white king e2, black king e4, black pawn e3", "e2e1 e4d3 e1d1 e3e2 d1e1 d3e3"),
        new EndgamePuzzle("Back-Rank Mate", "Mate in 1","white king g1, white rook e1, black king g8, black pawn f7, black pawn g7, black pawn h7", "e1e8"),
        new EndgamePuzzle("Promotion race", "Queen your pawn first", "White king a2, white pawn b6, black king h5, black pawn g3", "b6b7 g3g2 b7b8")
    };

public int size(){
    return puzzles.length;
}

public EndgamePuzzle get(int index){
    return puzzles[index];
    }

}

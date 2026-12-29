public class OpeningBook {
    private OpeningLine[] lines = {
        new OpeningLine("Italian Game", "white", "Easy", "Quick developement aimed at f7.", "e2e4 e7e5 g1f3 b8c6 f1c4 f8c5", "Claim the center. Match in the center. Attack e5. Defend e5. Aim at f7. Aim at f2."),
        new OpeningLine("Ruy Lopez", "white", "Medium", "Pressure on the defender of e5.", "e2e4 e7e5 g1f3 b8c6 f1b5 a7a6", "King's pawn. Mirror it. Knight hits e5. Guard the pawn. Pin style bishop. Question the bishop."),
        new OpeningLine("Queen's Gambit", "white", "Medium", "Offer a wing pawn for the center.", "d2d4 d7d5 c2c4 e7e6 b1c3 g8f6", "Queen's pawn. Hold the center. Offer the c pawn. Support d5. Add pressure on d5. Develop and defend."),
        new OpeningLine("London System", "white", "Easy", "A solid setup you can repeat.", "d2d4 d7d5 g1f3 g8f6 c1f4 e7e6", "Queen's pawn. Meet it. Develop a knight. Same for black. Bishop out before e3. Open the bishop."),
        new OpeningLine("Sicilian Defense", "black", "Hard", "Fight for d4 from the flank.", "e2e4 c7c5 g1f3 d7d6 d2d4 c5d4 f3d4 g8f6", "King's pawn. Flank pawn. Knight out. Control e5. Open the center. Trade pawns. Recapture. Hit e4."),
        new OpeningLine("French Defense", "black", "Medium", "A strudy chain that strikes at e4.", "e2e4 e7e6 d2d4 d7d5 b1c3 g8f6", "King's pawn. Prepare d5. Two center pawns. Challenge e4. Defend e4. Attack e4 again"),
        new OpeningLine("Caro-Kann", "black", "Medium", "Support d5 and free the light bishop.", "e2e4 c7c6 d2d4 d7d5 b1c3 d5e4 c3e4 c8f5", "King's pawn. Prepare d5. Two center pawn. Challenge e4. Defend e4.Take it.Recapture.Free the bishop."),
        new OpeningLine("Dutch Defense", "black", "Hard", "Grab control of e4 with the f-pawn.","d2d4 f7f5 g2g3 g8f6 f1g2 e7e6", "Queen's pawn. Watch e4. Prepare a fianchetto. Guard e4. Bishop to the long diagonal. Open your bishop")
    };

    public int size(){
        return lines.length;
    }

    public OpeningLine get(int index){
        return lines[index];
    }
}

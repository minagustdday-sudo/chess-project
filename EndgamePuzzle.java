public class EndgamePuzzle {
    private String title;
    private String prompt;
    private String[] pieces;
    private String[] moves;

    public EndgamePuzzle(String title, String prompt, String pieces, String moves){
        this.title = title;
        this.prompt= prompt;
        this.pieces= pieces.split(",");
        this.moves = moves.split(" ");
    }

    public String getTitle(){
        return title;
    }
    
    public String getPrompt(){
        return prompt;
    }

    public String[] getPieces(){
        return pieces;
    }

    public String[] getMoves(){
        return moves;
    }

}

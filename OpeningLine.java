public class OpeningLine {
    private String title;
    private String side;
    private String difficulty;
    private String description;
    private String[] moves;
    private String[] hints;

public OpeningLine(String title, String side, String difficulty, String description, String moves, String hints){
    this.title=title;
    this.side=side;
    this.difficulty=difficulty;
    this.description=description;
    this.moves=moves.split(" ");
    this.hints= hints.split("\\.");
}

public String getTitle(){
    return title;
}

public String getSide(){
    return side;
}

public String getDifficulty(){
    return difficulty;
}

public String getDescription(){
    return description;
}

public String[] getMoves(){
return moves;
}

public String[] getHints(){
    return hints;
}

}

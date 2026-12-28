public abstract class ChessPiece {
    private String color;
    private String name;
    private char letter;
    private boolean hasMoved;

    public ChessPiece(String color, String name, char letter){
        this.color= color;
        this.name=name;
        this.letter=letter;
        this.hasMoved=false;
    }
    public abstract boolean canMove(Square from, Square to, ChessPiece[][] board);

    public String getColor(){
        return color;
    }
    public String getName(){
        return name;
    }
    public char getLetter(){
        if(color.equals("white")){
            return letter;
        }
        return Character.toLowerCase(letter);
    }
public boolean getHasMoved(){
    return hasMoved;
}
public void setHasMoved(boolean hasMoved){
    this.hasMoved= hasMoved;
}
}

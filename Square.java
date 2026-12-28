public class Square {
    private int row;
    private int col;

public Square(int row, int col){
    this.row=row;
    this.col=col;
}
public int getRow(){
    return row;
}
public int getCol(){
    return col;
}
public static Square fromText(String text){
    if(text.length() != 2){
        return null;
    }
    char file = text.charAt(0);
    char rank = text.charAt(1);
    int col = file - 'a';
    int row = '8' - rank;
    if(col < 0 || col > 7 || row < 0 || row > 7){
        return null;
    }
    return new Square(row, col);
}
public String toText(){
    char file=(char) ('a' + col);
    char rank= (char) ('8' - row);
    return "" + file + rank;
    }
    
}

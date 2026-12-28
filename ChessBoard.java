import java.util.ArrayList;

public class ChessBoard{
    private ChessPiece[][] board;
    private ArrayList<String> history;
    
public ChessBoard(){
    board = new ChessPiece[8][8];
    history = new ArrayList<String>();
}
public void clear(){
    board=new ChessPiece[8][8];
    history.clear();
}

public void reset(){
    clear();
    String backRow= "RNBQKBNR";
    for(int i=0; i<8; i++){
        board[0][i] = create("black", backRow.charAt(i));
        board[1][i] = new Pawn("black");
        board[6][i] = new Pawn("white");
        board[7][i] = create("white", backRow.charAt(i));
    }
}

private ChessPiece create(String color, char letter){
    switch(letter){
        case 'R':
            return new Rook(color);
        case 'N':
            return new Knight(color);
        case 'B':
            return new Bishop(color);
        case 'Q':
            return new Queen(color);
        case 'K':
            return new King(color);
        default:
            return new Pawn(color);
    }
}

public void place(String text){
    String[] parts = text.split(" ");
    String color = parts[0];
    String pieceName = parts[1];
    Square s= Square.fromText(parts[2]);
    char letter = pieceName.charAt(0);
    if(pieceName.equals("Knight")){
        letter = 'N';
    }
    board[s.getRow()][s.getCol()]= create(color, letter);
}

public void draw(){
    String line= " +---+---+---+---+---+---+---+---+";
    System.out.println(line);
    for(int i=0; i<8; i++){
        System.out.println((8-i)+ " |");
        for(int j=0; j<8; j++){
            char letter=' ';
            if(board[i][j] != null){
                letter = board[i][j].getLetter();
            }
            System.out.println(" "+letter+ " |");
        }
        System.out.println();
        System.out.println(line);
    }
    System.out.println(" a b c d e f g h");
}

public static boolean isPathClear(Square from, Square to, ChessPiece[][] b){
    int dr=0;
    if(to.getRow() > from.getRow()){
        dr=1;
    }else if(to.getRow()<from.getRow()){
        dr=-1;
    }
    int dc= 0;
    if(to.getCol()>from.getCol()){
        dc=-1;
    }
    int r = from.getRow() + dr;
    int c= from.getCol() + dc;
    while(r != to.getRow() || c != to.getCol()){
        if(b[r][c] != null){
            return false;
        }
        r=r +dr;
        c= c+ dc;
    }
    return true;
}
public ArrayList<String> getHistory(){
    return history;
    }
}
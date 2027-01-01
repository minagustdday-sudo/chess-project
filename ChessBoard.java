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
    String[] parts = text.trim().split("\\s+");
    String color = parts[0].toLowerCase();
    String pieceName = parts[1];
    Square s= Square.fromText(parts[2]);
    char letter = Character.toUpperCase(pieceName.charAt(0));
    if(pieceName.equalsIgnoreCase("Knight")){
        letter = 'N';
    }
    board[s.getRow()][s.getCol()]= create(color, letter);
}

public void draw(){
    String line= " +---+---+---+---+---+---+---+---+";
    System.out.println(line);
    for(int i=0; i<8; i++){
        System.out.print((8-i)+ " |");
        for(int j=0; j<8; j++){
            char letter=' ';
            if(board[i][j] != null){
                letter = board[i][j].getLetter();
            }
            System.out.print(" "+letter+ " |");
        }
        System.out.println();
        System.out.println(line);
    }
    System.out.println("   a   b   c   d   e   f    g    h");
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
        dc=1;
    }else if(to.getCol() < from.getCol()){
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

public boolean isInCheck(String color){
    Square king=null;
    for(int r=0; r<8; r++){
        for(int c=0; c<8; c++){
            ChessPiece p= board[r][c];
            if(p != null && p.getName().equals("King") && p.getColor().equals(color)){
                king = new Square(r, c);
            }
        }
    }
    if (king ==null){
        return false;
    }
    for(int r=0; r<8; r++){
        for(int c=0;c<8;c++){
            ChessPiece p= board[r][c];
            if(p != null && !p.getColor().equals(color)){
                Square from = new Square(r, c);
                if (p.canMove(from, king, board)){
                    return true;
                }
            }
        }
    }
    return false;
}

public boolean isLegal(Square from, Square to, String color){
    ChessPiece p= board[from.getRow()][from.getCol()];
    ChessPiece target = board[to.getRow()][to.getCol()];
    if(p==null || !p.getColor().equals(color)){
        return false;
    }
    if(!p.canMove(from, to, board)){
        return false;
    }
    board[to.getRow()][to.getCol()] = p;
    board[from.getRow()][from.getCol()] = null;
    boolean safe = !isInCheck(color);
    board[from.getRow()][from.getCol()] = p;
    board[to.getRow()][to.getCol()]=target;
    return safe;
}

public boolean hasLegalMove(String color){
    for(int r1=0; r1<8; r1++){
        for(int c1=0; c1<8; c1++){
            for(int r2=0; r2<8; r2++){
                for(int c2=0; c2<8; c2++){
                    Square from = new Square(r1, c1);
                    Square to = new Square(r2, c2);
                    if(isLegal(from, to, color)){
                        return true;
                    }
                }
            }
        }
    }
    return false;
}

public boolean move(String text, String color){
    if(text.length() != 4){
        return false;
    }
    Square from = Square.fromText(text.substring(0,2));
    Square to= Square.fromText(text.substring(2,4));
    if(from == null || to == null){
        return false;
    }
    if(!isLegal(from, to, color)){
        return false;
    }
    ChessPiece p= board[from.getRow()][from.getCol()];
    if(p.getName().equals("Pawn") && (to.getRow() == 0 || to.getRow() == 7)){
        p = new Queen(color);
    }
    p.setHasMoved(true);
    board[to.getRow()][to.getCol()]=p;
    board[from.getRow()][from.getCol()]=null;
    history.add(text);
    return true;
}

public ArrayList<String> getHistory(){
    return history;
    }
}
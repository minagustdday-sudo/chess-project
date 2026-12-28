public class Knight extends ChessPiece {
    public Knight(String color){
        super(color, "Knight", 'N');
    }
    public boolean canMove(Square from, Square to, ChessPiece[][] board){
        int rowDiff = Math.abs(to.getRow() - from.getRow());
        int colDiff = Math.abs(to.getCol() - from.getCol());
        if(rowDiff == 2 && colDiff == 1){
            return true;
        }
        if(rowDiff==1 && colDiff == 2){
            return true;
        }
        return false;
    }
}

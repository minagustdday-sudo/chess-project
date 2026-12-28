public class Pawn extends ChessPiece {
    public Pawn(String color){
        super(color, "Pawn", 'P');
    }
    public boolean canMove(Square from, Square to, ChessPiece[][] board){
        int step=1;
        int startRow = 1;
        if(getColor().equals("white")){
            step= -1;
            startRow = 6;
        }
        int rowDiff = to.getRow() - from.getRow();
        int colDiff = Math.abs(to.getCol()-from.getCol());
        ChessPiece target= board[to.getRow()][to.getCol()];
        if(colDiff==1){
            if(rowDiff== step && target != null){
                return true;
            }
            return false;
        }
        if(colDiff != 0 || target != null){
            return false;
        }
        if(rowDiff==step){
            return true;
        }
        if(rowDiff==2 * step && from.getRow() == startRow && !getHasMoved()){
            if (board[from.getRow() + step][from.getCol()]==null){
                return true;
            }
        }
        return false;
    }
}

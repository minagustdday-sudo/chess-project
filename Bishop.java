public class Bishop extends ChessPiece {
    public Bishop(String color){
        super(color, "Bishop", 'B');
    }
    public boolean canMove(Square from, Square to, ChessPiece[][] board){
    int rowDiff = Math.abs(to.getRow() - from.getRow());
    int colDiff = Math.abs(to.getCol()- from.getCol());
    if(rowDiff == colDiff && rowDiff >0){
        return ChessBoard.isPathClear(from, to, board);
    } 
    return false;
    }
}

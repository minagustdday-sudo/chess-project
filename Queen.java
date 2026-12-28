public class Queen extends ChessPiece {
    public Queen(String color){
        super(color, "Queen", 'Q');
    }
    public boolean canMove(Square from, Square to, ChessPiece[][] board){
        int rowDiff=Math.abs(to.getRow() - from.getRow());
        int colDiff= Math.abs(to.getCol()-from.getCol());
        if(rowDiff == 0 || colDiff == 0 || rowDiff == colDiff){
            return ChessBoard.isPathClear(from, to, board);
        }
        return false;
    }
}

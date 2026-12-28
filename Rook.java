public class Rook extends ChessPiece {
    public Rook(String color){
        super(color, "Rook", 'R');
    }
    public boolean canMove(Square from, Square to, ChessPiece[][] board){
        int rowDiff = Math.abs(to.getRow() - from.getRow());
        int colDiff = Math.abs(to.getCol() - from.getCol());
        if(rowDiff==0 || colDiff ==0){
            return ChessBoard.isPathClear(from, to, board);
        }
        return false;
    }
}

public class King extends ChessPiece{
    public King(String color){
        super(color, "King", 'K');
    }
    public boolean canMove(Square from, Square to, ChessPiece[][] board){
        int rowDiff = Math.abs(to.getRow()- from.getRow());
        int colDiff=Math.abs(to.getCol()- from.getCol());
        if(rowDiff<= 1&& colDiff <=1){
            return true;
        }
        return false;
    }
}

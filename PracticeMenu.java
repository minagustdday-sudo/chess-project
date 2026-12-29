import java.util.Scanner;
public class PracticeMenu {
 private Scanner in;
 private ChessBoard board;
 
 public PracticeMenu(Scanner in){
    this.in=in;
    this.board= new ChessBoard();
 }

private String ask(String prompt){
    System.out.println(prompt);
    return in.nextLine().trim().toLowerCase().replace(" ", "");
}

private String other(String color){
    if(color.equals("white")){
        return "black";
    }
    return "white";
}

public void freePlay(){
    board.reset();
    String turn = "white";
    while(true){
        board.draw();
        if(!board.hasLegalMove(turn)){
            if(board.isInCheck(turn)){
                System.out.println("Checkmate! "+ other(turn) + " wins.");
            }else{
                System.out.println("Stalemate. Draw");
            }
            return;
        }
        String text = ask(turn + " move (e2e4, history, quit): ");
        if(text.equals("history")){
            System.out.println(board.getHistory());
        }else if(board.move(text, turn)){
            turn = other(turn);
        }else{
            System.out.println("Illegal move.");
            }
        }
    }
}

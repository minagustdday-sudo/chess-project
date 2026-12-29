import java.util.Scanner;
public class PracticeMenu {
 private Scanner in;
 private ChessBoard board;
 private OpeningBook book = new OpeningBook();
 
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

private int pick(int count){
    String text = ask("Number (0 to go back): ");
    for(int i=1; i<=count; i++){
        if(text.equals("" +i)){
        return  i - 1;
        }
    }
    return -1;
}

private OpeningLine pickOpening(){
    for(int i=0; i<book.size(); i++){
        OpeningLine o= book.get(i);
        System.out.println((i+1) + ". " + o.getTitle() + " ("+ o.getSide() + ", " + o.getDifficulty() + ")");
    }
    int choice = pick(book.size());
    if(choice<0){
        return null;
    }
    System.out.println(book.get(choice).getDescription());
    board.reset();
    return book.get(choice);
}

public void stepThrough(){
    OpeningLine o = pickOpening();
    if (o == null){
        return;
    }
    String turn= "white";
    board.draw();
    String[] moves= o.getMoves();
    String[] hints = o.getHints();
    for(int i=0; i< moves.length; i++){
        if(ask("Enter for next move, q to quit: ").equals("q")){
            return;
        }
        board.move(moves[i], turn);
        board.draw();
        System.out.println(turn + " played " + moves[i] + ": " + hints[i]);
        turn = other(turn);
    }

}





}

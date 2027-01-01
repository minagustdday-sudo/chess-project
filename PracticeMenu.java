import java.util.Scanner;
public class PracticeMenu {
 private Scanner in;
 private ChessBoard board;
 private OpeningBook book = new OpeningBook();
 private EndgameBank bank = new EndgameBank();
 private PlayerStats stats;
 
 public PracticeMenu(Scanner in, PlayerStats stats){
    this.in=in;
    this.board= new ChessBoard();
    this.stats=stats;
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
        }else if(board.isInCheck(turn)){
            System.out.println("Check! " + turn+ " is in check (o.o)");
        }
        String text = ask(turn + " move (e2e4, history, quit): ");
        if(text.equals("quit")){
            return;
        }else if(text.equals("history")){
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

public void quiz(){
    OpeningLine o= pickOpening();
    if(o ==null){
        return;
    }
    String turn = "white";
    int rightCount = 0;
    int wrongCount = 0;
    String[] moves = o.getMoves();
    String[] hints = o.getHints();
    for(int i = 0; i < moves.length; i++){
        String answer = moves[i];
        if(turn.equals(o.getSide())){
            board.draw();
            String guess = ask("Your move (hint, quit): ");
            if(guess.equals("hint")){
                System.out.println(hints[i]);
                guess = ask("Your move: ");
            }
            if(guess.equals("quit")){
                return;
            }
            if(guess.equals(answer)){
                System.out.println("Correct!");
                stats.recordQuiz(true);
                rightCount++;
            }else{
                System.out.println("Book move is: "+ answer);
                stats.recordQuiz(false);
                wrongCount++;
            }
        }else {
            System.out.println("Opponent plays " + answer);
        }
        board.move(answer, turn);
        turn = other(turn);
    }
    board.draw();
    int total = rightCount + wrongCount;
    if(total>0){
        double pct = 100.0 * rightCount / total;
        System.out.printf("Line complete. Score: %d/%d (%.1f%%)%n", rightCount, total, pct);
    }
}

public void endgames(){
for(int i=0; i<bank.size(); i++){
    System.out.println((i+1)+". " + bank.get(i).getTitle());
}
int choice = pick(bank.size());
if(choice<0){
    return;
}
EndgamePuzzle p = bank.get(choice);
board.clear();
String[] pieces = p.getPieces();
for(int i=0;i<pieces.length; i++){
    board.place(pieces[i]);
}
System.out.println(p.getPrompt() + " You are white");
String[] moves = p.getMoves();
for(int i=0; i< moves.length; i+=2){
    board.draw();
    String guess = ask("Your move (quit): ");
    if(guess.equals("quit")){
        return;
    }
    if(!guess.equals(moves[i])){
        System.out.println("Not the winning idea. try the drill again");
        return;
    }
    board.move(guess, "white");
    if(i +1 < moves.length){
        board.move(moves[i+1], "black");
        System.out.println("Black plays: "+ moves[i+1]);
    }
}
board.draw();
System.out.println("Solved!!! :D");
stats.recordPuzzle();
}
public void showStats(){
    stats.print();
}






}
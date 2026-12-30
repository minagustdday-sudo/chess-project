import java.io.File;
    import java.io.FileWriter;
    import java.io.IOException;
    import java.util.Scanner;

public class PlayerStats {
private String playerName= "Player";
private int quizRight = 0;
private int quizWrong = 0;
private int puzzlesSolved= 0;
private int streak = 0;

public void setPlayerName(String name){
    if(name.length()>0){
        playerName = name;
    }
}
public void recordQuiz(boolean right){
    if(right){
        quizRight++;
        streak++;
    }else{
        quizWrong++;
        streak = 0;
    }
    save();
}

public void recordPuzzle(){
    puzzlesSolved++;
    save();
}

public double getAccuracy(){
    int total = quizRight + quizWrong;
    if(total ==0){
        return 0.0;
    }
    return 100.0* quizRight / total;
}
public void print(){
    System.out.println("Player: " + playerName);
    System.out.println("Quiz right: "+ quizRight + " wrong: "+ quizWrong);
    System.out.printf("Accuracy: %.1f%%%n", getAccuracy());
    System.out.println("Puzzles solved: "+ puzzlesSolved+ " Streak: "+ streak);
}

public void save(){
    try{
        FileWriter out = new FileWriter("stats.txt");
        out.write(playerName+"\n");
        out.write(quizRight + "\n");
        out.write(quizWrong+ "\n");
        out.write(puzzlesSolved + "\n");
        out.write(streak + "\n");
        out.close();
    }catch(IOException e){
        System.out.println("Couldn't save stats xP");
    }
}

public boolean load(){
    try{
        Scanner file= new Scanner(new File("stats.txt"));
        playerName = file.nextLine();
        quizRight = Integer.parseInt(file.nextLine());
        quizWrong = Integer.parseInt(file.nextLine());
        puzzlesSolved = Integer.parseInt(file.nextLine());
        streak = Integer.parseInt(file.nextLine());
        file.close();
        return true;
    }catch(Exception e){
        return false;
    }
}

}

import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner in= new Scanner(System.in);
        boolean running=true;
        PracticeMenu menu = new PracticeMenu(in);
        while(running){
            System.out.println("\nPawnPath");
            System.out.println("1. Free Play");
            System.out.println("2. Opening Step-Through");
            System.out.println("3. Opening Quiz");
            System.out.println("4. Endgame Drills");
            System.out.println("5. Stats");
            System.out.println("0. Exit");
            System.out.println("Choice: ");
            String choice = in.nextLine().trim();
            if(choice.equals("1")){
                menu.freePlay();
            }else if(choice.equals("2")){
                menu.stepThrough();
            }else if(choice.equals("3")){
                menu.quiz();
            }else if(choice.equals("4")){
                System.out.println("Endgame drills coming soon");
            }else if(choice.equals("5")){
                System.out.println("Stats coming soon");
            }else if(choice.equals("0")){
                running=false;
            }else{
                System.out.println("REMEMBER: Pick 0 to 5. DOUBLE CHECK YOUR DIGITS.");
            }
        }
        in.close();
    }
}
import java.util.Random;
import java.util.Scanner;

class Game{
    public int number;
    public int inNum;
    public int NoOfGuesses = 0;

    public int getNoOfGuesses(){
        return NoOfGuesses;
    }
    public void setNoOfGuesses(int NoOfGuesses){
        this.NoOfGuesses = NoOfGuesses;
    }
    Game() {
        Random ra = new Random();
        this.number = ra.nextInt(1,100);
    }
    void takeUserInput(){
        System.out.print("Guess the Number: ");
        Scanner sc = new Scanner(System.in);
        inNum = sc.nextInt();
        sc.close();
    }
    boolean isCorrectNumber(){
        NoOfGuesses++;
        if(inNum == number){
            System.out.format("Yes you guessed it right, it was %d.\nYou guessed it at %d attempts.",number,NoOfGuesses);
            return true;
        }
        else if(inNum>number){
            System.out.println("Try something Smaller.");
            return false;
        }else if(inNum<number){System.out.println("Try Something Higher.");return false;}

        else{return false;}
    }   
}
public class Exe3ByOop {
public static void main(String[] args) {
    
    Game g =new Game();
    boolean a=false;
    do { 
        g.takeUserInput();
        a=g.isCorrectNumber();
    } while (a==false);
}
}

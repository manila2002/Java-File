import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.Random;
public class NumberGame{
    public static void main(String[]agrs)
    throws IOException{
        BufferedReader reader=new BufferedReader(new InputStreamReader(System.in));
        Random rand=new Random();
        int totalScore=0,round=0;
        String playAgain;
        System.out.println("Welcome to number guessing game!\n");

        do{
            int number=rand.nextInt(100)+1;
            int attempts=5;
            boolean guessed=false;
            round++;
            System.out.println("Round "+round+": Guess a number between 1 to 100 . You have "+attempts+" times");
            while(attempts>0){
                System.out.println("Enter Guess: ");
                int guess=Integer.parseInt(reader.readLine());
                attempts--;
                if(guess==number){
                    System.out.println("Correct");
                    guessed=true;
                    totalScore=totalScore+(5-attempts);
                    break;
                }else{
                    System.out.println(guess>number?"Too high":"Too Low");
            if(attempts>0)
                System.out.println("Attempts left:"+attempts);
            }
        }
        if(!guessed){
            System.out.println("Out of attempts! Number was: " + number);
        }
        System.out.println("Play Again?(Yes/no)");
        playAgain=reader.readLine();
    }while(playAgain.equalsIgnoreCase("Yes"));
    System.out.println("\nGame Over!");
    System.out.println("Total Rounds Played: " + round);
    System.out.println("GameOver! Round: "+round+" TotalScore: "+totalScore);
    }
}
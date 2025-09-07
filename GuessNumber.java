
import java.util.Scanner;
import java.util.Random;

public class GuessNumber {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        Random random= new Random();// create  a RANDOM object to generate random number
        int lowerbounds=1;
        int upperbounds=100;
        // Genrate a random number between specified range
        int numbertoguess= random.nextInt(upperbounds-lowerbounds+1);
        int attempt=0;
        int maxattempt=10;
        System.out.println("Welcome to the Number Guessing Game!!");
        System.out.println("I have selected a number betwwen "+ lowerbounds+"and "+upperbounds+" Can you guess it?");
        while (attempt<maxattempt){
            System.out.println("Enter your guess number: ");
            int userGuess=sc.nextInt();
            attempt++;
            if(userGuess==numbertoguess){
                System.out.println("Congrats you guess the number in "+ attempt+" attempts");
                break;
            } else if(userGuess<numbertoguess){
                System.out.println("Try again Higher number!!");
            }else{
                System.out.println("Try a lower number!!");
            }
            if(attempt==maxattempt){
                System.out.println("Sorry you reached the maximum number of attempts. Ther correct answer was: "+numbertoguess);

            }
            System.out.println("Thanks for Playing!!");

        }

    }
}




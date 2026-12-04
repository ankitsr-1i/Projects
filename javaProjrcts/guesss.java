import java.util.Random;
import java.util.Scanner;
public class guesss {
    
    public static void main (String ar []) {
    
        Random rc = new Random();
        Scanner sc = new Scanner(System.in);
        
        int random = rc.nextInt(1,101);
        
        System.out.println("Guess the number between 1 to 100 in 5 attempts");
        
        int guess = sc.nextInt();
        
        int  attempts=0;
        
        while(attempts<5) {
            
            if(guess < random){
                
                System.out.println("Guess is low! try again");
                attempts++;
                guess = sc.nextInt();
                
            }
            else if(guess > random){
                
                 
                System.out.println("Guess is high! try again");
                attempts++;
                guess = sc.nextInt();
               
                
            }
            else{
                
                
                System.out.println("You did it! guess is ritgh");
                break;
                
            }
            
            
            if(attempts == 4 ){
                
                System.out.println("You lose!");
                 
                System.out.println("The number is : "+ random);
                break;
            }
        }
        
       
        sc.close();
        
        return;
        
    }

}

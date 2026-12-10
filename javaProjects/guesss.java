import java.util.Random;
import java.util.Scanner;
public class guesss {
    
    public static void main (String ar []) {
    
        Random rc = new Random();
        Scanner sc = new Scanner(System.in);
        
        int random = rc.nextInt(1,101);
            
        System.out.println("Guess the number between 1 to 100 in 5 attempts ");
        
        int  attempts=0;
        
        System.out.print(attempts+1 +":- ");
        int guess = sc.nextInt();
        
        
        
        
        while(attempts<5) {
            
            if(guess < random){
                
                System.out.println("Guess is low! try again ");
                attempts++;
                
                
            }
            else if(guess > random){
                
                 
                System.out.println("Guess is high! try again ");
                attempts++;
              
               
                
            }
            else{
                
                
                System.out.println("You did it! guess is ritgh");
                break;
                
            }
            
            
            if(attempts == 5  ){
                System.out.println();
                
                System.out.println("You lose!");
                 
                System.out.println("The number is : "+ random);
                break;
            }
            
            System.out.print(attempts+1 +":- ");
            guess = sc.nextInt();
            
        }
        
       
        sc.close();
        
        return;
        
    }

}

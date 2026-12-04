import java.util.Scanner; 
import java.util.Random;


public class rockPapperScissor{
      
      
      public static void main(String Modi[]){
        
        Scanner sc = new Scanner(System.in); 
        
        Random random = new Random();
        
        String [] computerOption = {"rock","papper","scissor"};
        String userOption;
        int i=0,rc;
        
        String status = "yes";
        
        do{
          
          System.out.print("Eneter your move (rock,papper,scissor):- ");
          userOption=sc.nextLine().toLowerCase();
          
          
          if (!userOption.equals("rock") && !userOption.equals("papper") 
              && !userOption.equals("scissor")){
                
                System.out.println("Enter valid choice ");
                continue;
              }
          
          rc=random.nextInt(0,3);
          
          System.out.println(computerOption[rc]);
          
          if(userOption.equals(computerOption[rc]))
          {
            System.out.println("It's a tie "); 
          }
          else if (userOption. equals("rock") && computerOption[rc].equals("scissor") ||
                   userOption. equals("scissor") && computerOption[rc].equals("papper") ||
                   userOption. equals("papper") && computerOption[rc].equals("rock") )
                   {
                     System.out.println("You win!");
                   }
          else
          {
            System.out.println("You Loss!");
          }
          
          
          
          
          System.out.print("Do you want to play more! (yes/no):- ");
          status = sc.nextLine().toLowerCase();
          
          while(!status.equals("yes") && !status.equals("no") ){
            
            System.out.print("please enter a valid answer:- ");
            status = sc.nextLine().toLowerCase();
            
          }
          
          System.out.println("______________________________");
        
        }while(!status.equals("no"));
            
        System.out.println("Thank You ");  
              
      }
    
} 











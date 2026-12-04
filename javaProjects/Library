
import java.util.Scanner;

class libraryWork{
    
    int i;
    String []Books; 
    String name;
    int Bookno[] ;
    
   libraryWork(){
       
       this.Books = new  String[10];
       
       this.Bookno = new int [10];
       
       this.i = 0; 
       
   }
    

    
   Scanner sc = new Scanner(System.in); 
    
   void addBook() {
       
       if( i < 10) {
           
           System.out.println("_________________________________");
                   
           System.out.println("Enter book Name to add in Library");
           Books[i] = sc.nextLine();
           i++;
           Bookno[i-1]=i;
           
           System.out.println("Book added succesfuly");
               
       } 
       else {
           
            System.out.println("There is no more space for books!");    
           
       }
      
       
   } 
    
   void showBook() {
       
       int j;
       
       System.out.println("_________________");
       
       for (j=0; j<i ; j++) {
           
           if(Bookno[j] == 0) {
               
               continue;
           }
           System.out.println( j+1 +" "+Books[j]);
           
       }
       
      
       
   }
       
   void issueBook(){
       
       int no;
       
     System.out.println("_____________________________");
       
       
       System.out.println("Enter Book no ");
       no = sc.nextInt();
       
       if ( no <=0 ||  no >i) {
           
           System.out.println(no+" is invalid no try again");
           return;
       }
       
       
       
       System.out.println("_______________________________");
       
       for(int j=0; j<i; j++) {
           
           if (no == Bookno[j]) {
               
               System.out.println("Book is issued succesfully");
               Bookno[no-1] = 0;
               
               return;
               
           }
           
       }
       
       System.out.println("Book is not avalable for issue");
       
       
       
   } 
    
   void returnBook() {
       
       int no ;
       System.out.println("________________________");
       System.out.println("Enter Book no for return ");
       
       no = sc.nextInt();
       
       if(no <=0 || no>i)
       {
           System.out.println("Invalid book no try again ");
           return;
       }
      
       
       if( Bookno[no-1] == 0 ) {
           
           System.out.println("Your book is succesfuly returned ");
           Bookno[no-1] = no;
           return;
       }
       
       
       
       System.out.println("Return unsuccesful");
       
   } 
    
}



class libraryInternalWork{
    
    libraryWork l[] = new libraryWork[10];
    
    Scanner sc = new Scanner(System.in);
    
    static int i;
    
    void addLibrary() {
        
        if(i==10){
            
            System.out.println("There is no more space for library!");
            return;
            
        }
        
        l[i] = new libraryWork();
        
        System.out.println("Enter the name of library");
        
        l[i].name = sc.nextLine();
        
        System.out.println("the library has been added!");
        i++;
        
        
    }
    
    int chosseLibrary() {
        
        int j;
        
        System.out.println("____________________________");
        
        for(j=0; j<i; j++) {
            
            
            System.out.println("* " + l[j].name);
            
        }
        
        System.out.println("____________________________");
        
        System.out.println("Enter the name of Library");
        
        String name2 = sc.nextLine();
        
        for(j=0; j<i; j++) {
            
            if(name2.equals(l[j].name)) {
                
                System.out.println("The Library has been chossed!");
                return j;
                
                
            }
        }
        
        if(j==i) {
            
            return -1;
            
        }
        
       return j; 
    }
    
    
    void libraryOperation() {
        
        System.out.println("Chosse your library");
        
        int j = chosseLibrary();
        
        if(j==-1) {
            
            System.out.println("Your library has not found!");
            return ;
        }
        
        int choice = 0;
        
        while( choice != 5 ) {
            
            System.out.println("___________________________________________________________");
            
            System.out.println("Welcome to the Library, You can select the following operatons");
            
            System.out.println("___________________________________________________________");
            
            System.out.println("1:- Add Books\n2:- Show Book\n3:- Issue Book\n4:- Return Book\n5:- EXIT");
            
            choice = sc.nextInt();
            
            switch(choice) {
                
                case 1:
                l[j].addBook(); 
                break;
                
                case 2: 
                l[j].showBook(); 
                break;
                
                case 3:
                l[j].issueBook(); 
                break;
                
                case 4:
                l[j].returnBook(); 
                break; 
                
                case 5:
                break;
                
                default:
                System.out.println("Enter a valid choice");
            }
            
            
            
        }
        
    }
    
    void showAvalableLibrary() {
        
        System.out.println("____________________________");
        
        for(int j=0; j<i; j++) {
            
            
            System.out.println(l[j].name);
            
        }
        
        System.out.println("____________________________");
    }
    
}


public class newLibrary2nd {
    
    public static void main(String[] args) {
        
        Scanner sc = new Scanner (System.in);
        
        libraryInternalWork l = new libraryInternalWork();
        
        int choice = 0;
        
          while( choice != 4 ) {
            
            System.out.println("___________________________________________________________");
            
            System.out.println("Welcome to the Libraries");
            
            System.out.println("___________________________________________________________");
            
            System.out.println("1:- Add Library\n2:- Show Library\n3:- Chosse Operarion in library\n4:- EXIT");
            
            choice = sc.nextInt();
            
            switch(choice) {
                
                case 1:
                l.addLibrary(); 
                break;
                
                case 2: 
                l.showAvalableLibrary(); 
                break;
                
                case 3:
                l.libraryOperation(); 
                break;
                
                case 4:
                break; 
                
                
                
                default:
                System.out.println("Enter a valid choice");
            }
            
            
            
        }
        
        
    }
}



import java.util.Scanner;
public class Voter {
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        System.out.println("Enter the age : ");
        int age = sc.nextInt();
       
        if(age>=18){
            System.out.println("You are major");
            System.out.println("Enter citizenship : ");
            String citz = sc.next();
            if(citz=="India"){
                System.out.println("You are eligible to vote");
            }
            else{
                System.out.println("You are not eligible to vote");
            }
        }
        else{
            System.out.println("You are not eligible to vote");
        }
        sc.close();
        
    }



    
}

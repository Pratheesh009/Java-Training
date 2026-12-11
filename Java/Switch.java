import java.util.Scanner;
public class Switch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a  number : ");

        
        int atm = sc.nextInt();
        
        switch(atm){
            case 1 :
                System.out.println("Pin");
                break;
            case 2 :
                System.out.println("Withdraw");
                break;


            case 3 :
                System.out.println("Check balance");
                break;
            case 4 :
                System.out.println("Deposit");
                break;
            default :
                System.out.println("Invalid ");


             

        }
        sc.close();
        
        
    }
    
}

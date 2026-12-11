import java.util.Scanner;
public class Purchase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter purchase amount: ");
        int amnt = sc.nextInt();
        
        if(amnt>=5000){
            System.out.println("You can get dicount as per your membership type");
            System.out.println("Enter membership type: ");
            String mempt = sc.next();
            if(mempt=="Premium"){
                System.out.println("20% discount");

            }
            else if(mempt=="Regular"){
                System.out.println("10% discount");
            }

        }
        else if(amnt<5000&&amnt>=2000){
            System.out.println("5% discount");
        }
        else{
            System.out.println("No discount");
        }
        sc.close();
        
    }
    
}

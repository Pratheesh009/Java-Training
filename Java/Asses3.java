import java.util.Scanner;
public class Asses3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number ");
        int num = sc.nextInt();
        if(num>0){
            System.out.println("Positive ");
        }
        else{
            System.out.println("Negative");
        }
        String result = (num>=35) ? "Pass" : "Fail";
        sc.close();
        }
        











        
    }
    


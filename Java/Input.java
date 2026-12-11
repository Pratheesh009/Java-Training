
import java.util.Scanner;
public class Input {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your name : ");
        String Name = sc.nextLine();
        System.out.println("Enter yor age : ");
        int age = sc.nextInt();
        System.out.println(Name);
        System.out.println(age);
        sc.close();



    }
    
}

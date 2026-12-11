import java.util.Scanner;
public class Temperature{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter room temperature : ");
        double Temp = sc.nextDouble();
        if(Temp<=45.33){
            System.out.println("It is very cold ");
            if(Temp<30){
                System.out.println("It is very very cold cold");

            }
            else{
                System.out.println("It is not very very cold cold ");
            }


        }
        else{
            System.out.println("It is hot");
        }
        sc.close();
    }
    
}

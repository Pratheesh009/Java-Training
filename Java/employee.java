import java.util.*;
public class employee {
    static int[] salary = new int[100];
    static int count = 0;

    static void empname(String name){
        System.out.println("Employee name :" + name);

    }
    static void salary(int s){
        salary[count] = s;
        count++;
        System.out.println("Salary" + s);
    }
    static void highestsalary(){
        if(count == 0){
            System.out.println("No salary Entered ");

        }
        int max = salary[0];
        for(int i= 0; i < count; i++){
            if(max>salary[i]){
                max = salary[i];
            }
        }
        System.out.println("Highestsalary :" + max);

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of employees :");
        int n = sc.nextInt();
        for(int i = 0; i < n; i++){
            System.out.println("Enter name :");
            String name = sc.nextline();
            sc.next
        }

    }
    
}

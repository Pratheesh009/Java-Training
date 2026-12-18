public class bankmethods {
    String name;
    long Accno;
    double Balance;

    void account(){
        System.out.println("Holder Nmae : " + name);
        System.out.println("Accountno :" + Accno);
        System.out.println("Balance :" + Balance);


    }
    public static void main(String[] args) {
        bankmethods b1 = new bankmethods();
        b1.name = "Pratheesh S Y";
        b1.Accno = 14345678899L;
        b1.Balance = 54000.897;

        b1.account();

        System.out.println();

        bankmethods b2 = new bankmethods();
        b2.name = "Ronaldo";
        b2.Accno = 76875544332L;
        b2.Balance = 7655443282.8675;

        b2.account();



    }






    
}

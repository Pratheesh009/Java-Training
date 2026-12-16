public class functions {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Hello Java Programming");
        sb.append("to learn");
        System.out.println(sb);

        sb.insert(6,"Python");
        System.out.println(sb);

        sb.delete(0,5);
        System.out.println(sb);

        sb.deleteCharAt(17);
        System.out.println(sb);

        sb.replace(6,10,"C++");
        System.out.println(sb);

        sb.reverse();
        System.out.println(sb);
        
        System.out.println(sb.length());

        
        System.out.println(sb.charAt(12));

        
        System.out.println(sb.capacity());

        sb.setCharAt(14,'z');
        System.out.println(sb);





    }
    
}

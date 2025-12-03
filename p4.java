import java.util.Scanner;
public class p4 {
    public static void main(String[] args) {
        String a,b;
        int c;
        System.out.print("Enter the name:");
        Scanner sc = new Scanner(System.in);
        a = sc.nextLine();
        System.out.print("Enter your entry number:");
        Scanner sd = new Scanner(System.in);
        b = sd.nextLine();
        System.out.print("Enter your age:");
        Scanner sf = new Scanner(System.in);
        c = sf.nextInt();
        System.out.println("My name is "+a);
        System.out.println("My entry number is "+b);
        System.out.println("My age is "+c);
        

    }
}

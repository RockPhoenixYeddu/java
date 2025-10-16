import java.util.Scanner;

public class Main {
    public static void main(String args[]){
//        int e;
//        int f;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter value for a :- ");
//        e = sc.nextInt();

        System.out.println("Enter value for b :- ");
//        f =sc.nextInt();

//        Addition add = new Addition(e, f);

        Addition add = new Addition(sc.nextInt(), sc.nextInt());

//     add.a = 10;
//     add.b = 20;
        int c = add.sum();
        int d = add.sub();
        System.out.println("The sum is : " + c);
        System.out.println("The Difference is : " + d);
    }
}
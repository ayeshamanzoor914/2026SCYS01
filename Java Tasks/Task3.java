import java.util.Scanner;
class  Task3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter 1st numbers: ");
        int a = sc.nextInt();
        System.out.print("Enter 2nd numbers: ");
       int  b = sc.nextInt();
        System.out.print("Enter 3rd numbers: ");
       int  c = sc.nextInt();

        int middle;
        if ((a >= b && a <= c) || (a >= c && a <= b))
            middle = a;
        else if ((b >= a && b <= c) || (b >= c && b <= a))
            middle = b;
        else
            middle = c;

        System.out.println("Middle number = " + middle);
    }
}

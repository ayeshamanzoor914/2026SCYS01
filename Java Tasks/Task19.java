import java.util.Scanner;
class Task19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s = sc.nextLine();

        boolean found = false;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            int count = 0;
            for (int j = 0; j < s.length(); j++)
                if (s.charAt(j) == ch) count++;

            if (count == 1) {
                System.out.println("First non-repeating character = " + ch);
                found = true;
                break;
            }
        }
        if (!found) System.out.println("none");
    }
}

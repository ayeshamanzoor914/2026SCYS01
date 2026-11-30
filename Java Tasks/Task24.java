import java.util.Scanner;
class Task24 {
    static void permute(char[] chars, int index) {
        if (index == chars.length) {
            System.out.println(new String(chars));
            return;
        }
        for (int i = index; i < chars.length; i++) {
            char temp = chars[index];
            chars[index] = chars[i];
            chars[i] = temp;

            permute(chars, index + 1);

            temp = chars[index];
            chars[index] = chars[i];
            chars[i] = temp;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string with distinct characters: ");
        String s = sc.nextLine();
        permute(s.toCharArray(), 0);
    }
}
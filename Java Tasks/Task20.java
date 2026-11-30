class Task20{
    static boolean isArmstrong(int n) {
        int digits = 0, temp = n;
        do {
            digits++;
            temp /= 10;
        } while (temp > 0);

        int sum = 0;
        temp = n;
        do {
            int digit = temp % 10;
            int power = 1;
            for (int i = 0; i < digits; i++) power *= digit;
            sum += power;
            temp /= 10;
        } while (temp > 0);

        return sum == n;
    }

    public static void main(String[] args) {
        for (int i = 1; i <= 1000; i++)
            if (isArmstrong(i)) System.out.print(i + " ");
        System.out.println();
    }
}
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        for (int i = 0; i < t; i++) {
            int n = scanner.nextInt();
            int ones = 0, twos = 0;

            for (int j = 0; j < n; j++) {
                int w = scanner.nextInt();
                if (w == 1) ones++;
                else twos++;
            }

            int total = ones + 2 * twos;

            if (total % 2 != 0) {
                System.out.println("NO");
            } else {
                int half = total / 2;
                if (half % 2 == 0 || (half % 2 == 1 && ones > 0)) {
                    System.out.println("YES");
                } else {
                    System.out.println("NO");
                }
            }
        }

        scanner.close();
    }
}
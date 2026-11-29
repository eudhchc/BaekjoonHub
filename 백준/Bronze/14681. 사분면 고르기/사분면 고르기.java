import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int A, B;
        A = scanner.nextInt();
        B = scanner.nextInt();
        if (A > 0 && B > 0) {
            System.out.print(1);
        } else if (A < 0 && B > 0) {
            System.out.print(2);
        } else if (A < 0 && B < 0) {
            System.out.print(3);
        } else {
            System.out.print(4);
        }
    }
}
import java.util.Scanner;
class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int number1 = scanner.nextInt();
        int number2 = scanner.nextInt();
        int A = number2%10;
        int B = number2/10%10;
        int C = number2/100;
        System.out.println(number1*A);
        System.out.println(number1*B);
        System.out.println(number1*C);
        System.out.println(number1*A+number1*B*10+number1*C*100);
    }
}
import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int age = scanner.nextInt();
        String full_name = scanner.nextLine();
        System.out.printf("%s, возраст, %d", full_name, age);
    }
}

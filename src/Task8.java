import java.util.Scanner;

public class Task8 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int x;
        do {
            x = Integer.parseInt(s.nextLine());
        }while (x < 1 || x > 10);
    }
}

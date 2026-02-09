import java.util.Scanner;

public class Task5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int score = Integer.parseInt(scanner.nextLine());
        if(score < 0 || score > 100){
            System.out.println("Некорретный ввод");
            return;
        }
        if(score >= 90){
            System.out.println("A");
        } else if (score >= 75) {
            System.out.println("B");
        } else if (score >= 60) {
            System.out.println("C");
        }else {
            System.out.println("D");
        }
    }
}

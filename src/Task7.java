import java.util.Scanner;

public class Task7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = Integer.parseInt(scanner.nextLine());
        if(n < 1){
            System.out.println("Некорретный ввод");
            return;
        }
        for (int i=1; i<=n; i++){
            System.out.printf("%d -> %d\n", i, i*i);
        }
    }
}

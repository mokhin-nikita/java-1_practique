import java.util.Scanner;

public class Task9 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        final int SIZE = 5;
        int[] arr = new int[SIZE];
        int sum = 0;
        for(int i=0; i<SIZE; i++){
            arr[i] = Integer.parseInt(s.nextLine());
            sum += arr[i];
        }
        double avg = sum / (double)SIZE;
        System.out.printf("Сумма: %d, Среднее значение: %f", sum, avg);
    }
}

import java.util.Scanner;

public class Task6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int command;
        int balance = 100;
        do {
            command = Integer.parseInt(scanner.nextLine());
            switch (command){
                case 1:
                    System.out.printf("Баланс: %d", balance);
                    break;
                case 2:
                    int value = Integer.parseInt(scanner.nextLine());
                    if(value >= 0) balance += value;
                    else System.out.println("Ошибка");
                    break;
                case 3:
                    break;
                default:
                    System.out.println("Неизвестная команда");
            }
        }while (command != 3);
    }
}

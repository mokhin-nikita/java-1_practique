public class Task2 {
    public static void main(String[] args){
        double width = 800d, height = 450d;
        double area = width * height;
        System.out.println(area);
        final double DISCOUNT_RATE = .1;
        double prize = 1000;
        double priceAfterDiscount = prize + prize * DISCOUNT_RATE;
        System.out.println(priceAfterDiscount);
    }
}
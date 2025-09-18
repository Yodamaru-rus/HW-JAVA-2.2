public class Main {
    public static void main(String[] args) {
//Задание 2
        System.out.println("Задание 2");
        int gift = 0;
        int balance = 50;
        int refill = 90000;
        if (refill > 1000) {
            gift = refill / 100;
            balance = balance + refill + gift;
        } else {
            balance = balance + refill;
        }
        System.out.println("Ваш итоговый счет: " + balance);
        if (gift > 0) {
            System.out.println("Количество бонусных рублей = " + gift);
        }
    }
}
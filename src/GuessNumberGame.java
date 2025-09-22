import java.util.Scanner;
import java.util.Random;

public class GuessNumberGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        int secretNumber = rand.nextInt(100) + 1; // Số bí mật từ 1 đến 100
        int guess;
        int tries = 0;

        System.out.println("Chào mừng bạn đến với game Đoán số!");
        System.out.println("Tôi đã chọn một số từ 1 đến 100. Hãy thử đoán xem!");

        do {
            System.out.print("Nhập số bạn đoán: ");
            guess = sc.nextInt();
            tries++;

            if (guess < secretNumber) {
                System.out.println("Số bạn đoán nhỏ hơn số bí mật.");
            } else if (guess > secretNumber) {
                System.out.println("Số bạn đoán lớn hơn số bí mật.");
            } else {
                System.out.println("Chúc mừng! Bạn đã đoán đúng số " + secretNumber + " sau " + tries + " lần đoán.");
            }
        } while (guess != secretNumber);

        sc.close();
    }
}

package exercise07;

import java.util.Random;
import java.util.Scanner;

public class Exercise07 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ" + "abcdefghijklmnopqrstuvwxyz" + "0123456789" + "@#$%^&*";
        System.out.print("Nhập vào một số nguyên: ");
        int n = sc.nextInt();

        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            int index = random.nextInt(chars.length());
            sb.append(chars.charAt(index));
        }

        System.out.println("Chuỗi ngẫu nhiên: " + sb.toString());
        sc.close();
    }
}

package exercise03;

import java.util.Scanner;

public class Exercise03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập vào một chuỗi: ");
        String text = sc.nextLine();

        String replacedString = text.replaceAll("[0-9]","*");

        System.out.println("Chuỗi sau khi thay thế: " + replacedString);

        sc.close();
    }
}

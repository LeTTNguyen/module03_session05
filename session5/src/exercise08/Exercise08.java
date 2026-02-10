package exercise08;

import java.util.Scanner;

public class Exercise08 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập vào một chuỗi: ");
        String text = sc.nextLine().trim();
        if(text == null || text.isEmpty()) {
            System.out.println("");
        }

        StringBuilder sb = new StringBuilder();

        char current = text.charAt(0);
        int count = 1;

        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == current) {
                count++;
            }else{
                sb.append(current).append(count);
                current = text.charAt(i);
                count = 1;
            }
        }
        sb.append(current).append(count);
        System.out.println("Chuỗi nén: " + sb.toString());

    }
}

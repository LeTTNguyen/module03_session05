package exercise01;

import java.util.Scanner;

public class Exercise01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập vào một chuỗi: ");
        String text = sc.nextLine().trim();

        System.out.print("Nhập từ cần tìm: ");
        String wordFind = sc.nextLine().trim();

        int index = text.indexOf(wordFind);

        if (index != -1) {
            System.out.println("Từ "+ wordFind + " xuất hiện tại vị trí " + index);
        }else{
            System.out.println("Không tìm thấy từ " + wordFind);
        }
        sc.close();

    }
}

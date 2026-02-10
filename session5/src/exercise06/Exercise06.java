package exercise06;

import java.util.Scanner;

public class Exercise06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String regexPass = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[!@#$%^&*()]).{8,}$";

        System.out.print("Nhập mật khẩu: ");
        String password = sc.nextLine();
        if (password.matches(regexPass)) {
            System.out.println("Mật khẩu hợp lệ");
        }else{
            System.out.println("Mật khẩu không hợp lệ");
        }
    }
}

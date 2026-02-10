package exercise09;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Exercise09 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập url: ");
        String url = sc.nextLine();
        String regex = "^(https?)://(([a-zA-Z0-9]+\\.)+[a-zA-Z]{2,})(/[^\\s]*)?$";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(url);
        if (matcher.matches()) {
            System.out.print("Giao thức: " + matcher.group(1) + ", Tên miền: " + matcher.group(2)  + ", Đường dẫn: " + (matcher.group(4) == null ? "Không có đường dẫn" : matcher.group(4)));
        }else{
            System.out.println("URL không hợp lệ");
        }
    }
}

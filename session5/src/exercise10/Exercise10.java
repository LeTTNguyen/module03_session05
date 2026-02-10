package exercise10;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Exercise10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập vào một chuỗi: ");
        String text = sc.nextLine();

        if (text != "") {
            String cleaned = text.replaceAll("[^a-zA-Z0-9 ]", "");

            System.out.println(cleaned.toLowerCase().trim());

            Pattern pattern = Pattern.compile("\\d+");
            Matcher matcher = pattern.matcher(cleaned);


            while (matcher.find()) {
                System.out.print("[" + matcher.group() + "]");
            }
        }else{
            System.out.println("Không có văn bản để xử lý");
        }
    }
}

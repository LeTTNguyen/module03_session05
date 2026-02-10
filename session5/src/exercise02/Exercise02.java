package exercise02;

public class Exercise02 {
    public static void main(String[] args) {
        StringBuilder originalString = new StringBuilder("Hello, Java World");

        System.out.println("Chuỗi ban đầu: " + originalString);

        originalString.delete(5,11);
        System.out.println("Chuỗi sau khi xóa: " + originalString);

        int indexStart = originalString.indexOf("World");
        if (indexStart != -1) {
            originalString.replace(indexStart,indexStart + 5,"Universe");
        }
        System.out.println("Chuỗi sau khi thay thế: " + originalString);


    }
}

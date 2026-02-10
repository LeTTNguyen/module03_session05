package exercise05;

public class Exercise05 {
    public static void main(String[] args) {
        long startTime, endTime;

        //Test String
        String str = "Hello";
        startTime = System.currentTimeMillis();
        for (int i = 0; i < 10000; i++) {
            str += " World";
        }
        endTime = System.currentTimeMillis();
        System.out.println("Time taken by String: " + (endTime - startTime) + "ms");

        //Test StringBuilder
        StringBuilder sb = new StringBuilder("Hello");
        startTime = System.currentTimeMillis();
        for (int i = 0; i < 1000000; i++) {
            sb.append(" World");
        }
        endTime = System.currentTimeMillis();
        System.out.println("Time taken by StringBuilder: " + (endTime - startTime) + "ms");

        //Test StringBuffer
        StringBuffer sbf = new StringBuffer("Hello");
        startTime = System.currentTimeMillis();
        for (int i = 0; i < 1000000; i++) {
            sbf.append(" World");
        }
        endTime = System.currentTimeMillis();
        System.out.println("Time taken by StringBuffer: " + (endTime - startTime) + "ms");


    }
}

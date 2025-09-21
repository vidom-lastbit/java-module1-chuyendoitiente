import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhập tiền USD");
        float money = scanner.nextFloat();
        float vmoney = money * 23000;
        long integerPart = (long) vmoney;
        long decimalPart = Math.round((vmoney - integerPart) * 100);
        String str = String.valueOf(integerPart);
        StringBuilder sb = new StringBuilder();
        int count = 0;
        for (int i = str.length() - 1; i >= 0; i--) {
            sb.insert(0, str.charAt(i));
            count++;
            if (count == 3 && i != 0) {
                sb.insert(0, '.');
                count = 0;
            }
        }
        if (decimalPart > 0) {
            sb.append(",").append(decimalPart);
        }

        System.out.println(money + " USD = " + sb.toString() + " VND");
    }
}

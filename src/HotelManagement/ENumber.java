package HotelManagement;
import java.util.Scanner;
public class ENumber {

    public static String generateNambiarNumber(String mobile) {
        StringBuilder result = new StringBuilder();
        int i = 0;

        while (i < mobile.length()) {
            int sum = 0;
            int firstDigit = mobile.charAt(i) - '0';
            boolean firstEven = (firstDigit % 2 == 0);

            while (i < mobile.length()) {
                int digit = mobile.charAt(i) - '0';
                sum += digit;
                i++;

                // Stop when sum parity is opposite to first digit parity
                if ((sum % 2 == 0 && !firstEven) || (sum % 2 != 0 && firstEven)) {
                    break;
                }
            }

            result.append(sum);
        }

        return result.toString();
    }

    public static void main(String[] args) {
    	try (Scanner z = new Scanner(System.in)) {
			String mobile = z.nextLine();
			System.out.println(generateNambiarNumber(mobile));
		}
    }
}
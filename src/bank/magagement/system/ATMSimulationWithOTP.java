
package bank.magagement.system;
import java.util.*;

public class ATMSimulationWithOTP {

    private static final String VALID_CARD_NUMBER = "cardnumber";
    private static final String VALID_PIN = "pinnumber";
    private static String generatedOTP;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to Secure ATM");

        System.out.print("Enter Card Number: ");
        String cardNumber = sc.nextLine();

        System.out.print("Enter PIN: ");
        String pin = sc.nextLine();

        if (authenticate(cardNumber, pin)) {
            generateOTP();
            System.out.println("OTP sent to your registered mobile number (for demo, check console)");

            System.out.print("Enter OTP: ");
            String userOTP = sc.nextLine();

            if (verifyOTP(userOTP)) {
                System.out.println("✅ OTP Verified. Login Successful!");
                // Proceed to ATM menu (withdraw, deposit, etc.)
            } else {
                System.out.println("❌ Invalid or Expired OTP. Access Denied.");
            }

        } else {
            System.out.println("❌ Invalid Card Number or PIN");
        }

        sc.close();
    }

    private static boolean authenticate(String cardNumber, String pin) {
        return cardNumber.equals(VALID_CARD_NUMBER) && pin.equals(VALID_PIN);
    }

    private static void generateOTP() {
        Random rand = new Random();
        int otp = 100000 + rand.nextInt(900000);
        generatedOTP = String.valueOf(otp);
        System.out.println("[Simulated SMS] Your OTP is: " + generatedOTP);

        // Start OTP expiration timer (30 seconds)
        Timer timer = new Timer();
        timer.schedule(new TimerTask() {
            public void run() {
                generatedOTP = null; // Expire OTP
            }
        }, 30 * 1000);
    }

    private static boolean verifyOTP(String userOTP) {
        return userOTP.equals(generatedOTP);
    }
}

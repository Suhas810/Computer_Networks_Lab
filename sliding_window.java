import java.util.Scanner;

public class SlidingWindowProtocol {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int totalFrames, windowSize;
        int base = 1;

        System.out.println("==================================");
        System.out.println("    SLIDING WINDOW PROTOCOL");
        System.out.println("==================================");

        System.out.print("Enter total number of frames: ");
        totalFrames = sc.nextInt();

        System.out.print("Enter window size: ");
        windowSize = sc.nextInt();

        if (totalFrames <= 0 || windowSize <= 0) {
            System.out.println(
                "Please enter positive values."
            );
            sc.close();
            return;
        }

        while (base <= totalFrames) {

            int end = Math.min(
                base + windowSize - 1,
                totalFrames
            );

            System.out.println("\nCurrent Window: ");

            for (int i = base; i <= end; i++) {
                System.out.print("[Frame " + i + "] ");
            }

            System.out.println("\n\nSending frames...");

            for (int i = base; i <= end; i++) {
                System.out.println("Frame " + i + " sent.");
            }

            System.out.println("\nReceiving acknowledgements...");

            for (int i = base; i <= end; i++) {
                System.out.println("ACK received for Frame " + i);
            }

            base = end + 1;

            if (base <= totalFrames) {
                System.out.println("\nWindow slides forward.");
            }
        }

        System.out.println(
            "\nAll frames transmitted successfully."
        );

        sc.close();
    }
}

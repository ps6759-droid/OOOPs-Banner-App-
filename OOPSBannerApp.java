import java.util.Scanner;

/**
 * UC8: Dynamic banner message using objects
 */

class BannerPrinter {

    private String message;

    public BannerPrinter(String message) {
        this.message = message;
    }

    public void printBanner() {
        System.out.println("Banner: " + message);
    }
}

public class OOPSBannerApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter banner text: ");
        String text = sc.nextLine();

        BannerPrinter banner = new BannerPrinter(text);
        banner.printBanner();

        sc.close();
    }
}
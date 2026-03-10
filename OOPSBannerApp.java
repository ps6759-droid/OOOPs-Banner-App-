/**
 * UC7: Demonstrates Encapsulation
 */

class BannerPrinter {

    private String message = "OOPS";

    public String getMessage() {
        return message;
    }

    public void printBanner() {
        System.out.println("Banner Message: " + message);
    }
}

public class OOPSBannerApp {

    public static void main(String[] args) {

        BannerPrinter banner = new BannerPrinter();
        banner.printBanner();

    }
}
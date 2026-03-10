/**
 * UC6: Object Oriented Banner Printer
 * Demonstrates class and object usage.
 */

class BannerPrinter {

    public void printBanner() {
        System.out.println("OOOO   OOOO   PPPP   SSSS");
        System.out.println("O  O   O  O   P  P   S");
        System.out.println("O  O   O  O   PPPP   SSS");
        System.out.println("O  O   O  O   P         S");
        System.out.println("OOOO   OOOO   P      SSSS");
    }
}

public class OOPSBannerApp {

    public static void main(String[] args) {

        BannerPrinter banner = new BannerPrinter();
        banner.printBanner();

    }
}
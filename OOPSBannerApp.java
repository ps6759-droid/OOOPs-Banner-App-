import java.util.Scanner;


public class OOPSBannerApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Text: ");
        String text = sc.nextLine();

        System.out.println("You entered: " + text);

        sc.close();
    }
}
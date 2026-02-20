import java.io.InputStream;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(InputStream.nullInputStream());
        System.out.println("Enter a year: ");
        int year = sc.nextInt();

        String result = getElementAnimal(year);
        System.out.println("year " + year + ": " + result);

        sc.close();
    }

    public static String getElementAnimal(int year) {
        String [] elements = {"wood", "fire", "earth", "metal", "water"};
        String [] animals = {"rat", "ox", "tiger", "rabbit", "dragon", "snake", "horse", "sheep", "monkey", "rooster", "dog", "pig"};

        int baseYear = 1984;
        int offset = year - baseYear;

        int elementIndex = ((offset % 10) + 10) % 10;
        elementIndex = elementIndex / 2;
        elementIndex = elementIndex % 5;

    }
}
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Podaj 1 liczbę: ");
        int a = scanner.nextInt();

        System.out.print("Podaj 2 liczbę: ");
        int b = scanner.nextInt();

        System.out.print("Podaj 3 liczbę: ");
        int c = scanner.nextInt();

        System.out.print("Podaj 4 liczbę: ");
        int d = scanner.nextInt();

        System.out.print("Podaj 5 liczbę: ");
        int e = scanner.nextInt();

        int suma = a + b + c + d + e;
        double srednia = suma / 5.0;

        System.out.println("Suma: " + suma);
        System.out.println("Średnia: " + srednia);

        scanner.close();
    }
}

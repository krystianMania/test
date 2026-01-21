package zad2;

public class Main {
    public static void main(String[] args) {

        //TODO: ZAD2. dla każdej liczby dwucyfrowej wypisz jej ilosc dzielników.

        for (int i = 10; i < 100; i++) {
            System.out.println("Liczba dzielnikow liczby " + i + " to " + getNumberOfDivisors(i));
        }
    }

    public static int getNumberOfDivisors(int number) {
        int counter = 0;
        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                counter++;
            }
        }
        return counter;
    }
}

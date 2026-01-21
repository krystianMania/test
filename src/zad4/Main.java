package zad4;

import java.io.*;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {

        //TODO: ZAD4. Zapytaj użytkownika o liczby rozdzielone spacją, następnie:
        // wypisz medianę wprowadzonych liczb.
        // wypisz liczbę z największą ilością dzielników.
        // wypisz wszystkie liczby pierwsze.

        Scanner scanner = new Scanner(System.in);

        System.out.println("Podaj liczby oddzielone spacja");
        String seriesOfNumbers = scanner.nextLine();


        String[] numbsersInString = seriesOfNumbers.split("\\s");
        int[] numbers = new int[numbsersInString.length];


        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = Integer.parseInt(numbsersInString[i]);
        }


        System.out.println("Mediana liczb wynosi " + getMedian(numbers));
        System.out.println();
        System.out.println("Liczb z najwieksza iloscia dzielnikow to " + getNumberWithTheMostDivisors(numbers));
        System.out.println();

        System.out.print("Liczby pierwsze to ");
        for (int i = 0; i < numbers.length; i++) {
            if (getNumberOfDivisors(numbers[i]) == 2) {
                System.out.print(numbers[i] + " ");
            }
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

    public static double getMedian(int[] array) {
        Arrays.sort(array);
        double median;
        if (array.length % 2 == 0) {
            int midOne = array.length / 2 - 1;
            int midTwo = array.length / 2;
            median = ((double) array[midOne] + array[midTwo]) / 2;
        } else {
            int mid = array.length / 2;
            median = array[mid];
        }
        return median;
    }

    public static int getNumberWithTheMostDivisors(int[] array) {
        int numberWithTheMostDivisors = array[0];
        for (int i = 0; i < array.length; i++) {
            if (getNumberOfDivisors(numberWithTheMostDivisors) < getNumberOfDivisors(array[i])) {
                numberWithTheMostDivisors = array[i];
            }
        }
        return numberWithTheMostDivisors;
    }


}

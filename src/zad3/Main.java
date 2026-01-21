package zad3;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        //TODO: ZAD3. Poproś użytkownika o podanie 10ciu roznych napisów.
        // Wpisz je wszystkie do tablicy a następnie:
        // wypisz najdłuższy napis i ile ma znaków.
        // wypisz najkrótszy napis i ile ma znaków.
        // wypisz ile jest palindromów wśród napisów. (palindrom to taki wyraz czytany od tyłu jest taki sam jak czytany od przodu np: kajak) [podczas porownania ignoruj wielkosc liter]

        Scanner scanner = new Scanner(System.in);
        String[] board = new String[10];

        int filled = 0;
        while (filled < board.length) {
            System.out.println("podaj napis");
            String word = scanner.next();
            if (!checkIfExists(board, word, filled)) {
                board[filled] = word;
                filled++;
            } else {
                System.out.println("juz wpisales ten napis");
            }
        }


        System.out.println(Arrays.toString(board));

        String longestElement = board[0];
        String shortestElement = board[0];
        int counterOfPalindromes = 0;

        for (String element : board) {
            if (element.length() > longestElement.length()) {
                longestElement = element;
            }
            if (element.length() < shortestElement.length()) {
                shortestElement = element;
            }
            if (element.equalsIgnoreCase(new StringBuilder(element).reverse().toString())) {
                counterOfPalindromes++;
            }
        }

        System.out.println("Najdluzszy napis to " + longestElement + ",a jego dlugosc to " + longestElement.length());
        System.out.println("Najdluzszy napis to " + shortestElement + ",a jego dlugos to " + shortestElement.length());
        System.out.println("Liczba plaindromow wsrod napisow to " + counterOfPalindromes);
    }

    public static boolean checkIfExists(String[] array, String word, int filled) {
        for (int i = 0; i < filled; i++) {
            if (array[i].equals(word)) {
                return true;
            }
        }
        return false;
    }

}

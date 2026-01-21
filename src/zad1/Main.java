package zad1;

public class Main {
    public static void main(String[] args) {

        //TODO: ZAD1. wypisz wszystkie liczby 3 cyfrowe ktorych suma cyfr dziesiatek i setek jest rowna cyfrze jednosci. np: 314 bo 3+1=4

        for (int i = 100; i < 1000; i++) {
            int number = i;
            String textNumber = Integer.toString(number);
            int numberOfHundredths = Integer.parseInt(Character.toString(textNumber.charAt(0)));
            int numberOfDecimals = Integer.parseInt(Character.toString(textNumber.charAt(1)));
            int numberOfDigits = Integer.parseInt(Character.toString(textNumber.charAt(2)));
            if (numberOfHundredths + numberOfDecimals == numberOfDigits) {
                System.out.println(number);
            }
        }

    }

}


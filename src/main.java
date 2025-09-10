import java.util.Random;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {

        System.out.println("MINIRÄKNARE");
        System.out.println("1: Addition");
        System.out.println("2: Subtraktion");
        System.out.println("3: Multiplikation");
        System.out.println("4: Division");
        System.out.println("5: Avsluta");
        System.out.println(" ");

        Scanner input = new Scanner(System.in);

        while (true) {

            System.out.println("Välj ett alternativ: ");
            int val = input.nextInt();

            if (val == 1) {
                Scanner inputNumber1 = new Scanner(System.in);
                System.out.println("Ange första talet: ");
                int number1 = inputNumber1.nextInt();

                Scanner inputNumber2 = new Scanner(System.in);
                System.out.println("Ange andra talet: ");
                int number2 = inputNumber2.nextInt();

                int result = number1 + number2;
                System.out.println("Resultat: " + result);
            }
            else if (val == 2) {
                Scanner inputNumber1 = new Scanner(System.in);
                System.out.println("Ange första talet: ");
                int number1 = inputNumber1.nextInt();

                Scanner inputNumber2 = new Scanner(System.in);
                System.out.println("Ange andra talet: ");
                int number2 = inputNumber2.nextInt();

                int result = number1 - number2;
                System.out.println("Resultat: " + result);
            }
            else if (val == 3) {
                Scanner inputNumber1 = new Scanner(System.in);
                System.out.println("Ange första talet: ");
                int number1 = inputNumber1.nextInt();

                Scanner inputNumber2 = new Scanner(System.in);
                System.out.println("Ange andra talet: ");
                int number2 = inputNumber2.nextInt();

                int result = number1 * number2;
                System.out.println("Resultat: " + result);
            }
            else if (val == 4) {
                Scanner inputNumber1 = new Scanner(System.in);
                System.out.println("Ange första talet: ");
                int number1 = inputNumber1.nextInt();

                Scanner inputNumber2 = new Scanner(System.in);
                System.out.println("Ange andra talet: ");
                int number2 = inputNumber2.nextInt();

                int result = number1 / number2;
                System.out.println("Resultat: " + result);
            }
            else if (val == 5) {
                System.out.println("Tack för att du använde programmet!");
                break;
            }
            else {
                System.out.println("Du har angett fel val!");
            }
        }

    }
}
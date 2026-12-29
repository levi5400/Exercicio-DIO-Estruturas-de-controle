import java.util.Scanner;
public class Main {
    static void main(String[] args) {
        var scanner = new Scanner(System.in);

        System.out.println("Digite um número: ");
        var number1 = scanner.nextInt();

        System.out.println("Digite outro maior que o primeiro: ");
        var number2 = scanner.nextInt();

        while (number2 <= number1){
            System.out.println("Tem que ser um número MAIOR do que o PRIMEIRO: ");
            number2 = scanner.nextInt();
        }

        System.out.println("Escolha ímpar [1] ou par [2]: ");
        var option = scanner.nextInt();

        while (option >=3 || option <= 0) {
            System.out.println("ÍMPAR OU PAR, ANIMAL! \n 1 OU 2, ESCOLHE: ");
            option =scanner.nextInt();
        }

        for (var i = number2; i >= number1; i--) {
            var toVerify = i % 2;
            if (toVerify == 0 && option == 2) {
                System.out.println(i);
            } else if (toVerify != 0 && option == 1) {
                System.out.println(i);
            }
        }
    }
}
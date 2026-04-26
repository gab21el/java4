import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Escreva um número: ");
        int number = Integer.parseInt(scanner.nextLine());
        tabuada(number);
        menuOpcoes(0,scanner);
        scanner.close();
    }

    public static void tabuada(int numero) {
        int cont = 1;
        int resultado = 0;
        while (cont <= 10) {
            resultado = (numero * cont);
            System.out.println(numero + "x" + cont + "=" + resultado);
            cont++;

        }
    }
    public static void menuOpcoes(int namber, Scanner scanner) {
        do {
            System.out.println("=== menu === \n Opção 1: continuar \n Opção 2: sair");
            namber = Integer.parseInt(scanner.nextLine());
                switch (namber) {
                    case 1:
                        System.out.println("Escreva uma palavra ou frase!");
                        String message = scanner.nextLine();
                        System.out.println(message);
                        break;
                    case 2:
                        System.out.println("Obrigado por utilizar o nosso sistema, espero que tenha gostado.");
                        break;
                    default:
                        System.out.println("Opção inválida, tente novamente.");
                }
        } while (namber != 2);


    }
}
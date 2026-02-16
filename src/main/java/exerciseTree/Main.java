package exerciseTree;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.println("Digite um número inteiro:");
            String numberString = scanner.next();
            int numberInt = Integer.parseInt(numberString);
            System.out.println("Número:" + numberInt);
        }catch (NumberFormatException exception){
            System.out.println("Erro ao tentar fazer parse com String " + exception.getMessage());
        } finally {
            System.out.println("Programa encerrado!");
        }

    }
}

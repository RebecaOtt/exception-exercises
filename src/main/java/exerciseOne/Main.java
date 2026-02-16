package exerciseOne;

public class Main {
    public static void main(String[] args) {
        int result = 0;

        try {
            int valueOne = 22;
            int valueTwo = 0;

            result = valueOne / valueTwo;
        }catch (ArithmeticException exception){
            System.out.println("Erro ao tentar divisão por zero: " + exception.getMessage());
        }

        System.out.println("Resultado:" + result);

    }
}

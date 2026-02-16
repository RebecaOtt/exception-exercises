package exerciseTwo;

public class Main {
    public static void main(String[] args) {
        try{
            String numberString = "2as";
            int numberInt = Integer.parseInt(numberString);
            System.out.println("Finalizado! Número: " + numberInt);

        }catch (NumberFormatException exception){
            System.out.println("Erro ao tentar fazer parse com a String " + exception.getMessage());
        }catch (NullPointerException exception){
            System.out.println("Erro ao tentar usar uma String nula " + exception.getMessage());
        }
    }
}

import java.util.Scanner;

public class Main {

    private final static Scanner scanner = new Scanner(System.in);
    private final static Car meuCarro = new Car("Esportivo");

    public static void main(String[] args) {
        scanner.useDelimiter("\\n");
        int option = -1;

        do {
            System.out.println("\n=== PAINEL DO CARRO: " + meuCarro.getName().toUpperCase() + " ===");
            System.out.println("Marcha Atual: " + meuCarro.getGear() + "ª | Velocidade: " + meuCarro.getSpeed() + " km/h");
            System.out.println("=================================");
            System.out.println("1 - Ligar o carro");
            System.out.println("2 - Acelerar (+1 km/h)");
            System.out.println("3 - Frear (-1 km/h)");
            System.out.println("4 - Subir Marcha (Ex: 1ª -> 2ª)");
            System.out.println("5 - Reduzir Marcha (Ex: 2ª -> 1ª)");
            System.out.println("6 - Virar para a Esquerda");
            System.out.println("7 - Virar para a Direita");
            System.out.println("8 - Desligar o carro");
            System.out.println("0 - Sair do Simulador");
            System.out.println("Escolha uma opção: ");

            option = scanner.nextInt();

            switch (option) {
                case 1 -> meuCarro.start();
                case 2 -> meuCarro.speedUp();
                case 3 -> meuCarro.slowDown();
                case 4 -> meuCarro.shiftGearUp();
                case 5 -> meuCarro.shiftGearDown();
                case 6 -> meuCarro.turnLeft();
                case 7 -> meuCarro.turnRight();
                case 8 -> meuCarro.turnOff();
                case 0 -> {
                    System.out.println("Saindo do simulador... Até logo!");
                    System.exit(0);
                }
                default -> System.out.println("Opção inválida!");
            }

        } while (true);
    }
}
public class Car {
    private final String name;
    private boolean running;
    private int gear;
    private int speed;

    public Car(String name) {
        this.name = name;
        this.running = false;
        this.gear = 0;
        this.speed = 0;
    }

    public void start() {
        if (running) { System.out.println("O carro já está ligado."); return; }
        running = true;
        System.out.println("O carro " + name + " ligou.");
    }

    public void turnOff() {
        if (gear == 0 && speed == 0) {
            running = false;
            System.out.println("O carro foi desligado.");
        } else {
            System.out.println("Erro: Para desligar, o carro precisa estar parado e em ponto morto.");
        }
    }

    public void speedUp() {
        if (!running) { System.out.println("O carro está desligado!"); return; }
        if (gear == 0) { System.out.println("O carro está em Ponto Morto. Não acelera."); return; }
        if (speed >= 120) { System.out.println("Velocidade máxima de 120km atingida."); return; }

        if (gear == 1 && speed == 20) { System.out.println("Limite da 1ª marcha atingido (20km). Suba a marcha."); return; }
        if (gear == 2 && speed == 40) { System.out.println("Limite da 2ª marcha atingido (40km). Suba a marcha."); return; }
        if (gear == 3 && speed == 60) { System.out.println("Limite da 3ª marcha atingido (60km). Suba a marcha."); return; }
        if (gear == 4 && speed == 80) { System.out.println("Limite da 4ª marcha atingido (80km). Suba a marcha."); return; }
        if (gear == 5 && speed == 100) { System.out.println("Limite da 5ª marcha atingido (100km). Suba a marcha."); return; }

        speed++;

        System.out.println("Acelerando... Velocidade atual: " + speed + " km/h");
    }

    public void slowDown() {
        if (!running) { System.out.println("O carro está desligado!"); return; }
        if (speed <= 0) { System.out.println("O carro já está parado."); return; }

        if (gear == 2 && speed == 21) { System.out.println("Reduza a marcha para continuar desacelerando com segurança."); return; }
        if (gear == 3 && speed == 41) { System.out.println("Reduza a marcha para continuar desacelerando com segurança."); return; }
        if (gear == 4 && speed == 61) { System.out.println("Reduza a marcha para continuar desacelerando com segurança."); return; }
        if (gear == 5 && speed == 81) { System.out.println("Reduza a marcha para continuar desacelerando com segurança."); return; }
        if (gear == 6 && speed == 101) { System.out.println("Reduza a marcha para continuar desacelerando com segurança."); return; }

        speed--;
        System.out.println("Desacelerando... Velocidade atual: " + speed + " km/h");
    }

    public void shiftGearUp() {
        if (!running) { System.out.println("O carro está desligado!"); return; }
        if (gear >= 6) { System.out.println("Já está na última marcha (6ª)."); return; }

        gear++;
        System.out.println("Marcha passada para: " + gear + "ª marcha.");
    }

    public void shiftGearDown() {
        if (!running) { System.out.println("O carro está desligado!"); return; }
        if (gear <= 0) { System.out.println("Já está em Ponto Morto."); return; }

        gear--;
        System.out.println("Marcha reduzida para: " + gear + "ª marcha.");
    }

    public void turnLeft() {
        if (!running) { System.out.println("O carro está desligado!"); return; }
        // Requisito: velocidade entre 1km e 40km
        if (speed >= 1 && speed <= 40) {
            System.out.println("O carro fez a curva para a esquerda com sucesso.");
        } else {
            System.out.println("Perigo! Velocidade inadequada para curvar (" + speed + " km/h).");
        }
    }

    public void turnRight() {
        if (!running) { System.out.println("O carro está desligado!"); return; }
        if (speed >= 1 && speed <= 40) {
            System.out.println("O carro fez a curva para a direita com sucesso.");
        } else {
            System.out.println("Perigo! Velocidade inadequada para curva (" + speed + " km/h).");
        }
    }

    public int getSpeed() { return speed; }
    public int getGear() { return gear; }
    public String getName() {return name; }
}
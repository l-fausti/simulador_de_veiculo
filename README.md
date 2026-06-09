# 🏎️ Simulador de Transmissão e Controle de Veículo (Car Simulator)

Este projeto apresenta um simulador interativo de veículo via terminal, desenvolvido em Java, que replica de forma realista o comportamento físico e mecânico de um automóvel. O sistema abrange funcionalidades essenciais como a ignição do motor, a gestão de velocidade com um limite de 6 marchas, um sistema de frenagem responsivo e a capacidade de realizar curvas dentro de parâmetros de segurança predefinidos.

O desenvolvimento deste software teve como objetivo principal a consolidação de conceitos de Programação Orientada a Objetos (POO) e a aplicação rigorosa de regras de negócio para garantir a integridade e o realismo da simulação.

🛠️ Regras de Negócio e Limites Mecânicos

O simulador bloqueia ações perigosas ou impossíveis através das seguintes validações:

1. **Estado do Motor:** O carro começa desligado e em ponto morto. Nenhuma função de movimento (acelerar, frear, virar) pode ser executada se o motor estiver desligado.

2. **Segurança ao Desligar:** O veículo só aceita o comando de desligar se estiver completamente parado (`0 km/h`) e em ponto morto (`Marcha 0`).

3. **Escalonamento de Marchas:** O sistema impede que o usuário "pule" marchas (ir da 2ª para a 5ª, por exemplo). O progresso deve ser linear, de 1 em 1.

4. **Física de Curvas:** O carro só tem estabilidade para virar (esquerda/direita) se estiver em movimento (mínimo `1 km/h`) e em velocidade segura de perímetro urbano (máximo `40 km/h`).

5. **Relação de Velocidade x Marcha:** A aceleração é limitada pelo teto mecânico de cada marcha:

    * **Marcha 0 (Ponto Morto):** Bloqueio total de aceleração.
    * **1ª Marcha:** Limite de `0 km/h` a `20 km/h`.
    * **2ª Marcha:** Limite de `21 km/h` a `40 km/h`.
    * **3ª Marcha:** Limite de `41 km/h` a `60 km/h`.
    * **4ª Marcha:** Limite de `61 km/h` a `80 km/h`.
    * **5ª Marcha:** Limite de `81 km/h` a `100 km/h`.
    * **6ª Marcha:** Limite de `101 km/h` a `120 km/h` (Velocidade máxima permitida).


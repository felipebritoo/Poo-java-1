public class Carro {
    String modelo;
    int velocidade;

    void acelerar() {
        velocidade += 20;
        System.out.println("O carro " + modelo + " está a " + velocidade + " km/h.");

        if( velocidade >= 100) {
            System.out.println("Cuidado! você está em alta velocidade!");
        }
    }

    void frear() {
        velocidade -= 10;

        if (velocidade < 0) {
            velocidade = 0;
            System.out.println("A velocidade não pode ser menor que zero!!");
        }

        System.out.println("A velocidade do carro diminuiu para " + velocidade + " km/h.");
    }
}

/*
entendendo isso:
modelo e velocidade -> atributos da classe Carro
acelerar -> métodos da classe
importante: o métodos está mudando o estado do atributo velocidade
 */
public class Main {
    static void main(String[] args) {

        //criar um objeto pessoa
        Pessoa p1 = new Pessoa();
        p1.setNome("Felipe");
        p1.setIdade(21);
        p1.apresentar();

        //criar uma segunda pessoa
        Pessoa p2 = new Pessoa();
        p2.setNome("Rafael");
        p2.setIdade(22);
        p2.apresentar();

        //criar uma terceira pessoa
        Pessoa p3 = new Pessoa();
        p3.setNome("Maria");
        p3.setIdade(-5);
        p3.apresentar();

        //criar um objeto carro
        Carro c1 = new Carro();
        c1.modelo = "Civic";
        c1.velocidade = 0;
        c1.acelerar();
        c1.acelerar();

        //criar um segundo carro
        Carro c2 = new Carro();
        c2.modelo = "Gol";
        c2.velocidade = 5;
        c2.acelerar();
        c2.acelerar();

        //criar um terceiro carro
        Carro c3 = new Carro();
        c3.modelo = "Golf gti";
        c3.velocidade = 40;
        c3.acelerar();
        c3.acelerar();
        c3.acelerar();
        c3.frear();
        c3.frear();
        c3.frear();
        c3.frear();
    }
}

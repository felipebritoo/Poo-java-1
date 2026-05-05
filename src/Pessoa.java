public class Pessoa {
    private String nome;
    private int idade;

    void setNome (String nome) {
        this.nome = nome;
    }

    void setIdade (int idade){
        if(idade >= 0){
            this.idade = idade;
        } else{
            System.out.println("A idade deve ser maior que 0!");
        }
    }

    void apresentar() {
        System.out.println("olá, meu nome é " + nome + " e tenho " + idade + " anos de idade. ");
    }
}

/*
entendendo isso:
nome e idade -> atributos da classe Pessoa
apresentar() -> métodos da classe
*/



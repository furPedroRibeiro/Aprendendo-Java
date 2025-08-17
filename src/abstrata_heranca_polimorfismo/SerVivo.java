package abstrata_heranca_polimorfismo;

public abstract class SerVivo {
    int idade;
    public SerVivo(int idade){
        this.idade = idade;
    }
    public abstract void respirar();
    public void dormir(){
        System.out.println("dormindo...");
    }
}

//essa é uma classe abstrata, a diferença dela pra interface é que aqui podemos fazer algumas implementações, mas ela também não pode ser instanciada
//para ter um objeto, precisamos de alguma classe que implemente essa classe abstrata
//Herança: uma classe "filha" herda atributos e métodos de outra classe "Mãe"

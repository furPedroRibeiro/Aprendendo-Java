package abstrata_heranca_polimorfismo;

//aqui a nossa classe herda comportamentos e atributos da classe mãe "SerVivo"

public class Humano extends SerVivo {
    public Humano(){
        //esse super faz com que a idade definida lá na classe mãe seja implementada aqui com algum valor
        super(42);
    }
    @Override
    public void respirar() {
        System.out.println(this.idade);
        System.out.println("Inalando e exalando oxigênio e CO2");
    }
    //temos o método respirar e o dormir
    //o método respirar ainda não foi implementado na classe mãe, então devemos implementá-lo aqui nessa classe filho
    //Contudo, o método dormir já foi implementado, e não precisa ser implementado aqui, ele é simplesmente herdado e está pronto para ser usado
}
//podemos criar um humano em alguma outra classe Main em algum lugar
//Obs: podemos fazer herança com qualquer classe, não precisa ser uma classe abstrata. Isso é muito útil quando temos classes mãe com características gerais comuns a variás outras classes.

//Polimorfismo: objetos do mesmo tipo e com os mesmos métodos podem ser implementados de maneiras diferentes, como 2 carros acelerando a 2 velocidades diferentes, polimorfismo é um conceito. Isso é muito usado com interfaces, Por exemplo a interface Carro e os objetos que implementam os métodos que estão nela de um jeito diferente.
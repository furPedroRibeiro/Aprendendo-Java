package interface_kipper;

public class Audi implements Carro{
    @Override
    public void acelerar(){
        System.out.println("Acelerando a 50km/h");
    }
    @Override
    public void freiar(){
        System.out.println("Desacelerando a 50km/h");
    }
    @Override
    public void parar(){
        System.out.println("Parando a 50km/h");
    }
    public void Audi(){

    }
}

//2 carros podem ser da classe "Carro" pois ambos implementam a interface mas de maneiras diferentes

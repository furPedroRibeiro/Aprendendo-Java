//pacotes(package) são usados para organizar as classes de acordo com sua similaridade
package curso_kipper;
//precisamos de pelo menos uma classe cqu o nome do arquivo para ser a classe principal que é enxergada na hora de compilar e etc
//Classe é um conceito abstrato que modela ou é o esqueleto dos objetos, é o que vai definir atributos e métodos
public class Classes{
    public static void main(String[] args){
        System.out.println("Hello World!");
        //isso aqui cria um objeto da classe carro, ou seja instancia a classe, instanciar quer dizer criar um objeto da classe
        Carroo meuCarroo = new Carroo("Audi C6");
        meuCarroo.acelerar();
    }
}

class Carroo{
    String modelo;
    //toda vez que um objeto é instanciado, esse construtor é executado, e toda instrução ou código precisa estar dentro de um construtor
    //esse é o construtor Carroo, então atribuimos valores aos atributos do carro aqui, e eles são passados quando o carro é criado lá em "Classes"
    public Carroo(String modelo){
        System.out.println("Carroo criado");
        //esse "this" quer dizer a instância atual, o objeto atual
        this.modelo = modelo;
    }
    //os métodos são implementações do que a classe faz, é como uma função
    //o método começa com quem tem acesso, depois o que ele retorna e o nome do método
    public void acelerar(){
        System.out.println("Acelerando o carro " + this.modelo);
    }

    //sobre os métodos, construtores, e inicialização:
    //o método é diferente do construtor no sentido de que o construtor é ativado quando quando o objeto é instanciado e geralmente leva o mesmo nome da classe
    //podemos definir também valores padrão para os atributos sempre que um objeto é instanciado usando apenas {}, mas isso não substitui o construtor e não pode receber parâmetros, é apenas para inicializar atributos.
    //construtor: é acionado sempre que um objeto é instanciado, pode receber parâmetros e deve sempre ter o mesmo nome da classe.
    //método, pode ser adicionado pelo construtor ou pela main de outra classe, serve para implementar o que a classe pode fazer, é como uma função.



    //modificadores de acesso(controlam a visibilidade): serve para definir quais classes tem acesso a uma outra classe específica
    //public => define que será acessível (visível) de qualquer lugar, mesmo estando em outro pacote, deve ser definido para o método principal de cada classe como nos exemplos. Para métodos, ele fica acessível de qualquer classe ou arquivo. Não é possível ter 2 classes públicas em um arquivo Java.
    //default => quando nenhum modificador é definido, todos que estão no mesmo pacote que a classe default conseguem acessa-lá(mesmo que seja um sub-pacote).
    //private => Para métodos, ele só fica visível dentro da classe em que está declarado, mesmo que a classe esteja no mesmo arquivo, só a classe "mãe" consegue acessar.
    //protected => fica visível dentro do mesmo pacote, em outro pacote não é possível acessar classes ou métodos dentro do primeiro pacote onde a classe ou método está com "protected".
}

//Interfaces: "contrato que as classes devem seguir" (tem exemplo de interface na pasta "curso_kipper")

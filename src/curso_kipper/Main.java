//definindo pacote
package curso_kipper;
//importando coisas e classes como "ArrayList"
import java.util.ArrayList;
//o nome da classe principal precisa ter o mesmo nome do arquivo em que ela está, e podemos declarar mais de uma classe por arquivo desde que a principal siga a regra anterior
// para definir uma classe como principal: escrevemos public na frente dela
public class Main{
    public static void main(String[] args){
        //para declarar uma variável: 'tipo nome;'
        int idade = 19;
        //para usar a variável
        idade = 20;
        /*também podemos declarar uma variável usando 'var idade = 9', o Java já vai inferir que o tipo da variável é int*/

        //Tipos primitivos de variáveis
        //sobre variáveis inteiras:
        /*
          byte => 8 bits => -128 a 127
          short => 16 bits => -32.768 a 32.767
          int => 32 bits => -2.147.483.648 a 2.147.483.647
          long => 64 bits => -9.223.372.036.854.775.808 a -9.223.372.036.854.775.807
         */
        //sobre números decimais
        /*
         float => 32 bits => precisão simples
         double => 64 bits => precisão dupla
        */
        //sobre strings:
        /*
         char => representa um único caractere: 'a' ou 'x'
         string => representa palavras: "Pedro", "Fernanda"
         Obs: String não é um tipo primitivo, ela é uma classe.
        */
        //E por último:
        /*
         boolean => true ou false
        */

        //declarando algumas variáveis:

        byte b = 100;
        short s = 10000;
        int i = 100000;
        long l = 1000000L;
        float f = 10.5f;
        double d = 20.5;
        char c = 'A';
        String name = "Pedro";
        boolean bool = false;

        //condicionais e instruções em geral que podem ser feitas:
        if(bool){
            System.out.println("Verdadeiro");
        } else {
            System.out.println("Falso");
        }

        //vetores(arrays) => servem para representar coleções de valores do mesmo tipo, e podemos criar vetores de qualquer tipo de variável

        int[] colecaoDeInteiros = {1,2,3,4,5};
        System.out.println("Número do vetor: " + colecaoDeInteiros[2]);
        //ou
        int[] meusNumeros = new int[10];
        //para vetores com tamanhos dinâmicos
        //vetores com tamanhos dinâmicos são chamados de ArrayList(que é uma classe)
        ArrayList<String> listaNomes = new ArrayList<>();

        listaNomes.add("Pedro");
        listaNomes.add("Louise");
        listaNomes.add("Rollheiser");

        System.out.println("O nome é: "+listaNomes.get(1)+"\n");

        listaNomes.remove(2);

        //loops

        for (int j = 0; j < listaNomes.size(); j++) {
            System.out.println("Nome: "+listaNomes.get(j));
        }
        //ou
        System.out.println("\n");
        for(String nome : listaNomes){
            System.out.println(nome);
        }
        //também tem do e do while

        //Casting => transformar o tipo de uma variável, exemplo: string => byte
        //é declarada uma variável nova, a variável não muda seu tipo
        double resultado = 0.0;
        int resultadoInt = (int) resultado;
        //casting implicito:
        int numero = 10;
        double numeroDouble = numero;
        //casting com string
        String meuString = "10";
        int meuStringInt = Integer.parseInt(meuString);
        
        String minhaString = String.valueOf(meuStringInt);
    }
}

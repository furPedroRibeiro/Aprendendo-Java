## Tratamento de excessões

A excessão pode ser causada por um erro ou uma série de fatores (divisão por zero por exemplo, ou acessar dado nulo, ou ler um arquivo corrompido)

### Como tratamos?

Vai aparecer quando tentarmos rodar o programar
Para resolver:

"

Try{

    AlgumaCoisa.acelerar();

} 

//pega a excessão que queremos tratar 

catch(NullPointerException 
exception){

//executa outra coisa no lugar do que era pra ser executado 

    System.out.println("Exceção tratada uhuu, vende o carro");

}

"

Temos também outras excessões como: IOException, ArithmeticException, entre outras.
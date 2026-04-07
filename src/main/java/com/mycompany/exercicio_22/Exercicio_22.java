
package com.mycompany.exercicio_22;

public class Exercicio_22 {

    public static void main(String[] args) {
       
        int i = 1;
        int soma = 0;
        int contador = 0;
        
        while (i <=1000){
            soma += i;
            contador++;
            i++;
    }
    
    double media = (double) soma / contador;

    System.out.println("Média: " + media);
}
}

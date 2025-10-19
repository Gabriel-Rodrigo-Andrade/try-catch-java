package Ex1;

import java.util.ArrayList;
import java.util.Arrays;

public class Exercicio1 {
   public static void main(String[] args) {
      try {
         ArrayList<Integer> numeros = new ArrayList<>(Arrays.asList(1, 2, 3));
         System.out.println(numeros.get(5));
      } catch (ArrayIndexOutOfBoundsException e) {
         // estrutura do catch exige um erro == 'ArrayIndexOu...' (próprio do java para
         // acessar um indice invalido no array)
         // exige tbm uma variavel para armazenar o erro = 'e' (usado para boa pratica,
         // mas pode ser qualquer nome)
         System.out.println("Erro: índice inválido!");
         System.out.println("Detalhe técnico: " + e.getMessage());
      }
   }
}

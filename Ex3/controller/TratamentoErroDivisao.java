package Ex3.controller;

import Ex3.model.*;
import Ex3.exceptions.*;

public class TratamentoErroDivisao {
   public static void main(String[] args) {
      try {
         int resultado = Exercicio3.dividir(10, 0);
         System.out.println("Resultado: " + resultado);
      } catch (DivisaoPorZeroException e) {
         System.out.println("Erro na divisão: " + e.getMessage());
      } finally {
         System.out.println("Processo finalizado");
      }
   }
}

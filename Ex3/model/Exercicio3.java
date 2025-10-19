package Ex3.model;

import Ex3.exceptions.*;

public class Exercicio3 {
   public static int dividir(int a, int b) throws DivisaoPorZeroException {
      if (b == 0) {
         throw new DivisaoPorZeroException("Ainda não inventaram a divisão por zero seu cracudo !!!");
      }
      return a / b;
   }
}

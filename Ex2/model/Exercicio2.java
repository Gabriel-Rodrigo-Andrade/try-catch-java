package model;

import exceptions.*;

public class Exercicio2 {
   public static void cadastrarUsuario(int idade) throws IdadeInvalidaException {
      if (idade < 18) {
         throw new IdadeInvalidaException("Usuário menor de 18 anos não pode ser cadastrado.");
         // to mandando essa mensagem lá pro exception
      }
      System.out.println("Usuário cadastrado com sucesso !");
   }
}

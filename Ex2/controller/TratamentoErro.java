package controller;

import exceptions.*;
import model.*;

public class TratamentoErro {
   public static void main(String[] args) {
      try {
         Exercicio2.cadastrarUsuario(17);
      } catch (IdadeInvalidaException e) {
         System.out.println("Erro capturado pelo controlador:");
         System.out.println(e.getMessage());
         // aqui ele vai usar a mensagem que ficou guardada lá no arquivo de exceptions
      } finally {
         System.out.println("Processo finalizado");
      }
   }
}

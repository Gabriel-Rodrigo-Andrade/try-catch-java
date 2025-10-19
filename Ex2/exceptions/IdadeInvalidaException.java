package exceptions;

public class IdadeInvalidaException extends Exception {
   public IdadeInvalidaException(String msg) {
      super(msg); // super é uma palavra reservada que serve para chamar ou acessar a classe pai
      // lembrando que a mensagem passada no model está guardada aqui
   }
}
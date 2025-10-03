package service;

public class DadosInvalidos extends RuntimeException {//nao precisa declarar throws toda hora
    public DadosInvalidos(String mensagem) {
        super(mensagem); // chama o construtor (constructor) da classe Exception
    }
}
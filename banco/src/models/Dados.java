package models;

import service.DadosInvalidos;

public class Dados {
    protected String nome;
    protected int numeroCartao;
    protected int senha;
    protected double saldo;

    public Dados(String nome, int numeroCartao, int senha, double saldo) {
        this.nome = nome;
        this.numeroCartao = numeroCartao;
        this.senha = senha;
        this.saldo = saldo;
    }

    // NOME
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
    // NOME

    // CARTAO
    public int getNumeroCartao() {
        return numeroCartao;
    }
    // CARTAO

    // SENHA
    public int getSenha() {
        return senha;
    }

    public void setSenha(int senha) {
        this.senha = senha;
    }
    // SENHA

    // SALDO
    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
    // SALDO

    public void depositar(double deposito) {
        if (deposito < 0) {
            throw new DadosInvalidos("Impossivel depositar esse valor");
        } else {
            this.saldo += deposito;
            System.out.println("Saldo R$" + this.saldo);
        }
    }

    public void sacar(double saque) {
        if (saque > this.saldo) {
            throw new DadosInvalidos("Impossivel fazer esse saque");
        } else {
            this.saldo -= saque;
            System.err.println("Saldo R$" + this.saldo);
        }
    }

    public String dadosGerais() {
        return "Dados Bancarios "
                + "Nome: " + nome
                + ", saldo: " + saldo
                + ", numero cartão: " + numeroCartao;
    }

}
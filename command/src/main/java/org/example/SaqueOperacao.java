package org.example;

public class SaqueOperacao implements Operacao {

    private ContaBancaria conta;
    private double valor;

    public SaqueOperacao(ContaBancaria conta, double valor) {
        this.conta = conta;
        this.valor = valor;
    }

    @Override
    public void executar() {
        this.conta.sacar(this.valor);
    }

    @Override
    public void cancelar() {
        this.conta.depositar(this.valor);
    }
}
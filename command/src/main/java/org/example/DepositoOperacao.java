package org.example;

public class DepositoOperacao implements Operacao {

    private ContaBancaria conta;
    private double valor;

    public DepositoOperacao(ContaBancaria conta, double valor) {
        this.conta = conta;
        this.valor = valor;
    }

    @Override
    public void executar() {
        this.conta.depositar(this.valor);
    }

    @Override
    public void cancelar() {
        this.conta.sacar(this.valor);
    }
}

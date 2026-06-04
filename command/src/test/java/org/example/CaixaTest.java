package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CaixaTest {

    Caixa caixa;
    ContaBancaria conta;

    @BeforeEach
    void setUp() {
        caixa = new Caixa();
        conta = new ContaBancaria("João", 1000.0);
    }

    @Test
    void deveExecutarDeposito() {
        Operacao deposito = new DepositoOperacao(conta, 500.0);
        caixa.executarOperacao(deposito);

        assertEquals(1500.0, conta.getSaldo());
    }

    @Test
    void deveExecutarSaque() {
        Operacao saque = new SaqueOperacao(conta, 200.0);
        caixa.executarOperacao(saque);

        assertEquals(800.0, conta.getSaldo());
    }

    @Test
    void deveCancelarUltimaOperacao() {
        Operacao deposito = new DepositoOperacao(conta, 500.0);
        Operacao saque = new SaqueOperacao(conta, 200.0);

        caixa.executarOperacao(deposito);
        caixa.executarOperacao(saque);
        caixa.cancelarUltimaOperacao();

        assertEquals(1500.0, conta.getSaldo());
    }
}
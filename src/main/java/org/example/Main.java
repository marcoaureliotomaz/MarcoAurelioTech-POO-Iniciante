package org.example;

import org.example.abstracao.certo.Cliente;
import org.example.abstracao.certo.ContaBancaria;
import org.example.abstracao.errado.SistemaFinanceiro;
import org.example.composicao.cliente.ClienteComposicao;
import org.example.composicao.cliente.Contato;
import org.example.composicao.cliente.Documento;
import org.example.composicao.cliente.Endereco;
import org.example.composicao.conta.ContaCorrenteComposicao;
import org.example.composicao.conta.ContaPoupancaComposicao;
import org.example.heranca.ContaCorrente;
import org.example.heranca.ContaPoupanca;
import org.example.polimorfismo.errado.PagamentoDTO;
import org.example.polimorfismo.certo.Boleto;
import org.example.polimorfismo.certo.Cartao;
import org.example.polimorfismo.certo.PagamentoService;
import org.example.polimorfismo.certo.Pix;
import org.example.polimorfismo.errado.PagamentoServiceRuim;
import org.example.polimorfismo.errado.TipoPagamento;

import java.math.BigDecimal;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //Polimorfismo
        System.out.println("Polimorfismo");
        System.out.println("Jeito Errado");
        PagamentoServiceRuim serviceErrado = new PagamentoServiceRuim();

        serviceErrado.processar(new PagamentoDTO(TipoPagamento.PIX, new BigDecimal("100.00")));
        serviceErrado.processar(new PagamentoDTO(TipoPagamento.CARTAO, new BigDecimal("250.00")));
        serviceErrado.processar(new PagamentoDTO(TipoPagamento.BOLETO, new BigDecimal("80.00")));
        System.out.println("Jeito Errado");

        System.out.println("Jeito Certo");
        PagamentoService serviceCerto = new PagamentoService();

        serviceCerto.processar(new Pix(), new BigDecimal("100.00"));
        serviceCerto.processar(new Cartao(), new BigDecimal("250.00"));
        serviceCerto.processar(new Boleto(), new BigDecimal("80.00"));
        System.out.println("Jeito Certo");
        System.out.println("Polimorfismo");



        //Polimorfismo


        //Composição

        ClienteComposicao clienteComposicao = new ClienteComposicao(
                "João da Silva",
                new Documento("123.456.789-00", "MG-12.345.678"),
                new Endereco("Rua A", "100", "Mossoró"),
                new Contato("joao@email.com", "(84) 99999-0000")
        );

        System.out.println("***************** COMPOSICAO *********************");
        System.out.println("=== Conta Corrente ===");
        ContaCorrenteComposicao contaCorrenteComposicao = new ContaCorrenteComposicao(
                "12345-6",
                "0001",
                clienteComposicao,
                1000.00,
                0.50
        );

        contaCorrenteComposicao.sacar(100);

        System.out.println("Conta Corrente");
        System.out.println("Titular:" + contaCorrenteComposicao.getTitular().getNome());
        System.out.println(contaCorrenteComposicao.getTitular().getDocumento());
        System.out.println(contaCorrenteComposicao.getTitular().getEndereco());
        System.out.println(contaCorrenteComposicao.getTitular().getContato());
        System.out.println("Agência: " + contaCorrenteComposicao.getNumeroConta() + " - Nr da Conta:" + contaCorrenteComposicao.getNumeroConta());
        System.out.println("Saldo : " + contaCorrenteComposicao.getSaldo());


        System.out.println("\n=== Conta Poupança ===");
        ContaPoupancaComposicao contaPoupancaComposicao = new ContaPoupancaComposicao(
                "98765-4",
                "0001",
                clienteComposicao,
                1000.00,
                0.01
        );

        contaPoupancaComposicao.aplicarRendimento();
        System.out.println("Conta Poupança");
        System.out.println("Titular:" + contaPoupancaComposicao.getTitular().getNome());
        System.out.println(contaPoupancaComposicao.getTitular().getDocumento());
        System.out.println(contaPoupancaComposicao.getTitular().getEndereco());
        System.out.println(contaPoupancaComposicao.getTitular().getContato());
        System.out.println("Agência: " + contaPoupancaComposicao.getNumeroConta() + " - Nr da Conta:" + contaPoupancaComposicao.getNumeroConta());
        System.out.println("Saldo : " + contaPoupancaComposicao.getSaldo());
        System.out.println("***************** COMPOSICAO *********************");

        //Composição






        //Hernança
        System.out.println("***************** HERANÇA *********************");
        System.out.println("=== Conta Corrente ===");
        ContaCorrente cc = new ContaCorrente(
                "12345-6",
                "0001",
                "Marco",
                1000.00,
                0.50
        );

        cc.sacar(100);
        System.out.println("Saldo CC: " + cc.getSaldo());

        System.out.println("\n=== Conta Poupança ===");
        ContaPoupanca cp = new ContaPoupanca(
                "98765-4",
                "0001",
                "Marco",
                1000.00,
                0.01
        );

        cp.aplicarRendimento();
        System.out.println("Saldo CP: " + cp.getSaldo());
        System.out.println("***************** HERANÇA *********************");


        //Jeito Errado de Abstração
        System.out.println("***************** ABSTRAÇÃO *********************");
        System.out.println("Jeito Errado de Abstração");
        SistemaFinanceiro sistemaFinanceiro = new SistemaFinanceiro();
        SistemaFinanceiro sistema = new SistemaFinanceiro();

        sistema.criarConta("João Silva", "123.456.789-00", "001-9");

        sistema.depositar(1000);
        sistema.sacar(300);

        sistema.imprimirResumo();
        System.out.println("Jeito Errado de Abstração");

        System.out.println("*************************************************");
        System.out.println("*************************************************");


        //Jeito Certo de Abratração
        System.out.println("Jeito Certo de Abratração");
        // Criando abstrações do domínio
        Cliente cliente = new Cliente("João Silva", "84646591057");
        ContaBancaria conta = new ContaBancaria("123-4", cliente);

        // Usando o sistema de forma clara e segura
        conta.depositar(1000.0);
        conta.sacar(250.0);

        // Exibindo estado através da abstração
        System.out.println("Cliente: " + cliente.getNome());
        System.out.println("Conta: " + conta.getNumero());
        System.out.println("Saldo atual: " + conta.getSaldo());
        System.out.println("Jeito Certo de Abratração");
        System.out.println("***************** ABSTRAÇÃO *********************");


    }
}
package com.example.pimobiles4.model;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class RascunhoPedidoTest {
    @Test public void extraiCamposRotuladosEPreservaDescricaoMultilinha() {
        RascunhoPedido pedido = RascunhoPedido.aPartirDoTexto(
                "Assunto: Wi-Fi instável\r\nCliente: Ana Silva\r\n"
                        + "E-mail: ana@example.com\r\nTelefone: (11) 90000-0000\r\n"
                        + "Descrição: A rede cai na recepção.\r\nAcontece de manhã.");
        assertEquals("Wi-Fi instável", pedido.titulo);
        assertEquals("Ana Silva", pedido.cliente);
        assertEquals("ana@example.com", pedido.email);
        assertEquals("(11) 90000-0000", pedido.telefone);
        assertEquals("A rede cai na recepção.\nAcontece de manhã.", pedido.descricao);
    }

    @Test public void mantemTextoLivreSemInventarCliente() {
        RascunhoPedido pedido = RascunhoPedido.aPartirDoTexto("Impressora travada\nFica no segundo andar.");
        assertEquals("Impressora travada", pedido.titulo);
        assertEquals("", pedido.cliente);
        assertEquals("Impressora travada\nFica no segundo andar.", pedido.descricao);
    }

    @Test public void entradaNulaProduzRascunhoVazio() {
        RascunhoPedido pedido = RascunhoPedido.aPartirDoTexto(null);

        assertEquals("", pedido.titulo);
        assertEquals("", pedido.cliente);
        assertEquals("", pedido.telefone);
        assertEquals("", pedido.email);
        assertEquals("", pedido.descricao);
    }

    @Test public void descartaTelefoneComTextoSemPerderDescricao() {
        RascunhoPedido pedido = RascunhoPedido.aPartirDoTexto(
                "Assunto: Impressora travada\nTelefone: ligar depois das 18h\n"
                        + "Descrição: Papel preso na bandeja.");

        assertEquals("", pedido.telefone);
        assertEquals("Impressora travada", pedido.titulo);
        assertEquals("Papel preso na bandeja.", pedido.descricao);
    }

    @Test public void limiteDeTextoNaoDivideEmojiAoMeio() {
        String prefixo = "a".repeat(RascunhoPedido.MAX_TEXTO - 1);
        String textoLongo = prefixo + "\uD83D\uDE00";

        String limitado = RascunhoPedido.limitarTexto(textoLongo);

        assertEquals(prefixo, limitado);
        assertEquals(RascunhoPedido.MAX_TEXTO - 1, limitado.length());
        // Um emoji completo que cabe no limite deve ser preservado.
        String textoNoLimite = "a".repeat(RascunhoPedido.MAX_TEXTO - 2) + "\uD83D\uDE00";
        assertEquals(textoNoLimite, RascunhoPedido.limitarTexto(textoNoLimite));
    }

}

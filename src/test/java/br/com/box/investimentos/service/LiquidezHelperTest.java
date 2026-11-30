package br.com.box.investimentos.service;

import br.com.box.investimentos.entity.Produto;
import br.com.box.investimentos.enums.RiscoProduto;
import br.com.box.investimentos.enums.TipoProduto;
import br.com.box.investimentos.factory.ProdutoFactory;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LiquidezHelperTest {

    private final LiquidezHelper helper = new LiquidezHelper();

    @Test
    void deveRetornarFalseQuandoProdutoNulo() {
        assertFalse(helper.temLiquidezDiaria(null));
    }

    @Test
    void deveRetornarFalseQuandoTipoNulo() {
        Produto produto = ProdutoFactory.criarProdutoValido();
        produto.setTipo(null);
        assertFalse(helper.temLiquidezDiaria(produto));
    }

    @Test
    void deveRetornarTrueParaTesouroDiretoSelic() {
        Produto produto = ProdutoFactory.criarProdutoComRisco(RiscoProduto.BAIXO);
        produto.setTipo(TipoProduto.TESOURO_DIRETO);
        produto.setNome("Tesouro Selic 2025");

        assertTrue(helper.temLiquidezDiaria(produto));
    }

    @Test
    void deveRetornarTrueParaCdbComLiquidezDiariaNoNome() {
        Produto produto = ProdutoFactory.criarProdutoComRisco(RiscoProduto.BAIXO);
        produto.setTipo(TipoProduto.CDB);
        produto.setNome("CDB Banco X Liquidez Diária");

        assertTrue(helper.temLiquidezDiaria(produto));
    }

    @Test
    void deveRetornarTrueParaFundoDI() {
        Produto produto = ProdutoFactory.criarProdutoComRisco(RiscoProduto.BAIXO);
        produto.setTipo(TipoProduto.FUNDO);
        produto.setNome("Fundo DI Caixa");

        assertTrue(helper.temLiquidezDiaria(produto));
    }

    @Test
    void deveRetornarFalseParaCdbSemLiquidezDiaria() {
        Produto produto = ProdutoFactory.criarProdutoComRisco(RiscoProduto.ALTO);
        produto.setTipo(TipoProduto.CDB);
        produto.setNome("CDB Banco X");

        assertFalse(helper.temLiquidezDiaria(produto));
    }

    @Test
    void deveRetornarFalseParaLci() {
        Produto produto = ProdutoFactory.criarProdutoComRisco(RiscoProduto.BAIXO);
        produto.setTipo(TipoProduto.LCI);
        produto.setNome("LCI Banco Y");

        assertFalse(helper.temLiquidezDiaria(produto));
    }

    @Test
    void deveRetornarFalseParaLca() {
        Produto produto = ProdutoFactory.criarProdutoComRisco(RiscoProduto.BAIXO);
        produto.setTipo(TipoProduto.LCA);
        produto.setNome("LCA Banco Z");

        assertFalse(helper.temLiquidezDiaria(produto));
    }
}

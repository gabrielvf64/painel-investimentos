package br.com.box.investimentos.service;

import br.com.box.investimentos.entity.Produto;
import br.com.box.investimentos.enums.TipoProduto;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class LiquidezHelper {

    public boolean temLiquidezDiaria(Produto produto) {

        if (produto == null || produto.getTipo() == null) {
            return false;
        }

        String nomeMaiusculo = produto.getNome() == null ? "" : produto.getNome().toUpperCase();

        if (produto.getTipo() == TipoProduto.TESOURO_DIRETO && nomeMaiusculo.contains("SELIC")) {
            return true;
        }

        if (produto.getTipo() == TipoProduto.CDB && nomeMaiusculo.contains("LIQUIDEZ DIÁRIA")) {
            return true;
        }

        if (produto.getTipo() == TipoProduto.FUNDO &&
                (nomeMaiusculo.contains("DI") || nomeMaiusculo.contains("CAIXA DI"))) {
            return true;
        }

        return produto.getTipo().isTipicamenteLiquido();
    }
}

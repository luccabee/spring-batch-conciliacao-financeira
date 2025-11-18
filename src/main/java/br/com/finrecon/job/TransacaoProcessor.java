package br.com.finrecon.job;

import br.com.finrecon.domain.Transacao;
import org.springframework.batch.item.ItemProcessor;

public class TransacaoProcessor implements ItemProcessor<Transacao,Transacao> {

@Override
public Transacao process(Transacao transacao) throws Exception {

    String descricao = transacao.getDescricao().toUpperCase();
    if (descricao.contains("UBER") || descricao.contains("99")) {
        transacao.setCategoria("TRANSPORTE");
    } else if (descricao.contains("AMAZON") || descricao.contains("MERCADO")) {
        transacao.setCategoria("COMPRAS ONLINE");
    } else if (descricao.contains("IFOOD") || descricao.contains("RESTAURANTE")) {
        transacao.setCategoria("ALIMENTACAO");
    } else {
        transacao.setCategoria("OUTROS");
    }


    return transacao;
}
}
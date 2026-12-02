package site;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.Collections;

public class AgenteLogistica implements AlertaProduto {
    private Map<String, Loja> melhoresOpcoes = new HashMap<>();
    @Override
    public void atualizar(Produto produto, Loja loja, String evento) {
        if (evento.equals("DISPONIVEL")) {
            calcularMelhoresOpcoes(produto);
        }
    }
    private void calcularMelhoresOpcoes(Produto produto) {
        Set<String> regioes = new HashSet<>();
        for (Loja loja : produto.getLojas()) {
            regioes.addAll(loja.getRegioes());
        }
        for (String regiao : regioes) {
            Loja melhorLoja = null;
            double menorFrete = Double.MAX_VALUE;
            for (Loja loja : produto.getLojas()) {
                Double frete = loja.getFrete(regiao);
                if (loja.isDisponivel() && frete != null && frete < menorFrete) {
                    menorFrete = frete;
                    melhorLoja = loja;
                }
            }
            if (melhorLoja != null) {
                melhoresOpcoes.put(regiao, melhorLoja);
            } else {
                melhoresOpcoes.remove(regiao);
            }
        }
    }
    public Loja getMelhorOpcao(String regiao) {
        return melhoresOpcoes.get(regiao);
    }
    public Map<String, Loja> getMelhoresOpcoes() {
        return Collections.unmodifiableMap(melhoresOpcoes);
    }
}

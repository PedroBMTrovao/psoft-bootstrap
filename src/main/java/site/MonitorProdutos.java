package site;

import java.util.ArrayList;
import java.util.List;

public class MonitorProdutos {
    private List<AlertaProduto> alertas = new ArrayList<>();
    public void adicionarAlerta(AlertaProduto alerta) {
        alertas.add(alerta);
    }
    public void removerAlerta(AlertaProduto alerta) {
        alertas.remove(alerta);
    }
    private void notificarAlertas(Produto produto, Loja loja, String evento) {
        for (AlertaProduto alerta : alertas) {
            alerta.atualizar(produto, loja, evento);
        }
    }
    public void produtoDisponivel(Produto produto, Loja loja) {
        loja.setDisponivel(true);
        notificarAlertas(produto, loja, "DISPONIVEL");
    }
    public void produtoEmPromocao(Produto produto, Loja loja, String codigo) {
        loja.setCodigoPromocional(codigo);
        notificarAlertas(produto, loja, "PROMOCAO");
    }
    public void atualizarPreco(Loja loja, double novoPreco) {
        loja.setPreco(novoPreco);
    }
    public void atualizarFrete(Loja loja, String regiao, double novoFrete) {
        loja.adicionarFrete(regiao, novoFrete);
    }
}

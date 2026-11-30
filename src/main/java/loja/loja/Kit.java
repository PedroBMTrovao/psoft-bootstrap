package loja;

import java.math.BigDecimal;
import java.util.List;
import java.util.ArrayList;

public class Kit implements Item {
  private String nome;
  private List<Item> itens;
  public Kit(String nome) {
    this.nome = nome;
    this.itens = new ArrayList<>();
  }
  public void add(Item item) {
    
  }
  public void remove(Item item) {
    
  }
  // Adicionado fora do modelo, é possível fazer sem, mas é mais demorado
  public String getNome() {
    return nome;
  }
  @Override
  public BigDecimal getPreco() {
    
  }
  @Override
  public String getItem() {
    
  }
}

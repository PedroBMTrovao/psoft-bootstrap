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
  @Override
  public BigDecimal getPreco() {
    
  }
  @Override
  public String getItem() {
    
  }
}

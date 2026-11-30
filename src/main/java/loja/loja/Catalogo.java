package loja;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Catalogo {
  private static Catalogo instance = null;
  private List<Item> itens;
  private Catalogo() {
    this.itens = new ArrayList<>();
  }
  public static Catalogo getInstance() {
    if (instance == null) {
      this.instance = new Catalogo();
    }
    return instance;
  }
  public void addProduto(String nome, String desc, BigDecimal preco) {
    if (nome == null) {
      return;
    }
    for (Item i : itens) {
      String itemNome = i.getItem();
      if (i instanceof Kit) {
        int idx = itemNome.indexOf(" (");
        if (idx != -1) {
          itemNome = itemNome.substring(0, idx);
        }
      }
      if (itemNome.equals(nome)) {
        return;
      }
    }
    itens.add(new Produto(nome, desc, preco));
  }
  public void addKit(String nome) {
    
  }
  public void addToKit(String item, String kit) {
    
  }
  public void remFromKit(String item, String kit) {
    
  }
  public BigDecimal getPreco(String item) {
    
  }
  public String getKitComposition(String kit) {
    
  }
}

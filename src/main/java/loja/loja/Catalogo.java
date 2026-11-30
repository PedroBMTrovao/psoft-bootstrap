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

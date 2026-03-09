package shop;

import java.math.BigDecimal;

public class Cart {

    int idCart;
    int idItem;
    int idClient;
    int quantite;
    BigDecimal priceTotal;
    int statut;

    String itemName;
    String itemPhoto; 
    int itemPrice; 

    public Cart() {}

    public Cart(int idCart, int idItem, int idClient, int quantite, BigDecimal priceTotal, int statut,
                String itemName, String itemPhoto, int itemPrice) {

        this.idCart = idCart;
        this.idItem = idItem;
        this.idClient = idClient;
        this.quantite = quantite;
        this.priceTotal = priceTotal;
        this.statut = statut;

        this.itemName = itemName;
        this.itemPhoto = itemPhoto;
        this.itemPrice = itemPrice;
    }

    public int getIdCart() { return idCart; }
    public void setIdCart(int idCart) { this.idCart = idCart; }

    public int getIdItem() { return idItem; }
    public void setIdItem(int idItem) { this.idItem = idItem; }

    public int getIdClient() { return idClient; }
    public void setIdClient(int idClient) { this.idClient = idClient; }

    public int getQuantite() { return quantite; }
    public void setQuantite(int quantite) { this.quantite = quantite; }

    public BigDecimal getPriceTotal() { return priceTotal; }
    public void setPriceTotal(BigDecimal priceTotal) { this.priceTotal = priceTotal; }

    public int getStatut() { return statut; }
    public void setStatut(int statut) { this.statut = statut; }

    public String getItemName() { return itemName; }
    public void setItemName(String itemName) { this.itemName = itemName; }

    public String getItemPhoto() { return itemPhoto; }
    public void setItemPhoto(String itemPhoto) { this.itemPhoto = itemPhoto; }

    public int getItemPrice() { return itemPrice; }
    public void setItemPrice(int itemPrice) { this.itemPrice = itemPrice; }
}

package shop;
import java.time.LocalDate;

public class Item {

    int idItem;
    int category;
    String name;
    String photo;
    String description;
    int price;
    int color;
    int brand;
    LocalDate putToSaleDate;

    public Item() {
    }

     public Item(int idItem, int category, String name, String photo, String description,
                int price, int brand, LocalDate putToSaleDate, int color) {
        this.idItem = idItem;
        this.category = category;
        this.name = name;
        this.photo = photo;
        this.description = description;
        this.price = price;
        this.brand = brand;
        this.putToSaleDate = putToSaleDate;
        this.color = color;
    }

    public Item(int idItem, int category, String name, String photo,
                String description, int price, int brand, LocalDate putToSaleDate) {

        this.idItem = idItem;
        this.category = category;
        this.name = name;
        this.photo = photo;
        this.description = description;
        this.price = price;
        this.brand = brand;
        this.putToSaleDate = putToSaleDate;
    }

    public int getIdItem() {
        return idItem;
    }

    public void setIdItem(int idItem) {
        this.idItem = idItem;
    }

    public int getCategory() {
        return category;
    }

    public void setCategory(int category) {
        this.category = category;
    }

    public int getColor() {
        return color;
    }

    public void setColor(int color) {
        this.color = color;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int getBrand() {
        return brand;
    }

    public void setBrand(int brand) {
        this.brand = brand;
    }

    public LocalDate getPutToSaleDate() {
        return putToSaleDate;
    }

    public void setPutToSaleDate(LocalDate putToSaleDate) {
        this.putToSaleDate = putToSaleDate;
    }
}

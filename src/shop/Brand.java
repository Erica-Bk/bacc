package shop;

public class Brand {
    int id_brand;
    String designation;

    public Brand() {
    }

    public Brand(String designation) {
        this.designation = designation;
    }

    public Brand(int id_brand, String designation) {
        this.id_brand = id_brand;
        this.designation = designation;
    }

    public int getIdBrand() {
        return id_brand;
    }

    public void setIdBrand(int id_brand) {
        this.id_brand = id_brand;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }
}
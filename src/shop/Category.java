package shop;

public class Category {
    int id_category;
    String designation;

    public Category() {
    }

    public Category(String designation) {
        this.designation = designation;
    }

    public Category(int id_category, String designation) {
        this.id_category = id_category;
        this.designation = designation;
    }

    public int getIdCategory() {
        return id_category;
    }

    public void setIdCategory(int id_category) {
        this.id_category = id_category;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }
}

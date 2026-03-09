package shop;

public class Color {

    private int idColor;
    private String designation;

    public Color(int idColor, String designation) {
        this.idColor = idColor;
        this.designation = designation;
    }

    public int getIdColor() {
        return idColor;
    }

    public void setIdColor(int idColor) {
        this.idColor = idColor;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }
}

package backoffice;

public class Remise {
    int idRemise;
    int minimumAchat;
    int reduction;  
    String typeRemise; 

    public Remise() {}

    public Remise(int idRemise, int minimumAchat, int reduction, String typeRemise) {
        this.idRemise = idRemise;
        this.minimumAchat = minimumAchat;
        this.reduction = reduction;
        this.typeRemise = typeRemise;
    }

    public int getIdRemise() { return idRemise; }
    public void setIdRemise(int idRemise) { this.idRemise = idRemise; }

    public int getMinimumAchat() { return minimumAchat; }
    public void setMinimumAchat(int minimumAchat) { this.minimumAchat = minimumAchat; }

    public int getReduction() { return reduction; }
    public void setReduction(int reduction) { this.reduction = reduction; }

    public String getTypeRemise() { return typeRemise; }
    public void setTypeRemise(String typeRemise) { this.typeRemise = typeRemise; }
}

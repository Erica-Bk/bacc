package model;

public class Condition {
    private int id;
    private int chiffre;
    private int idMatiere;
    private int idParametre;
    private int idOperateur;
    
    private Matiere matiere;
    private Parametre parametre;
    private Operateur operateur;

    public Condition() {
    }

    public Condition(int id, int chiffre, int idMatiere, int idParametre, int idOperateur) {
        this.id = id;
        this.chiffre = chiffre;
        this.idMatiere = idMatiere;
        this.idParametre = idParametre;
        this.idOperateur = idOperateur;
    }
    
    public void setId(int id) {this.id = id;}
    public int getId() {return id;}

    public void setChiffre(int chiffre) {this.chiffre = chiffre;}
    public int getChiffre() {return chiffre;}

    public void setIdMatiere(int idMatiere) {this.idMatiere = idMatiere;}
    public int getIdMatiere() {return idMatiere;}

    public void setIdParametre(int idParametre) {this.idParametre = idParametre;}
    public int getIdParametre() {return idParametre;}

    public void setIdOperateur(int idOperateur) {this.idOperateur = idOperateur;}
    public int getIdOperateur() {return idOperateur;}
    
    public void setMatiere(Matiere matiere) {this.matiere = matiere;}
    public Matiere getMatiere() {return matiere;}
    
    public void setParametre(Parametre parametre) {this.parametre = parametre;}
    public Parametre getParametre() {return parametre;}
    
    public void setOperateur(Operateur operateur) {this.operateur = operateur;}
    public Operateur getOperateur() {return operateur;}
}
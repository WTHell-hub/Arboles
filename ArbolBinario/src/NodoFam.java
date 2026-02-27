public class NodoFam {

    private String nom;
    private int edad;
    private NodoFam izq;
    private NodoFam der;

    public NodoFam(String nom, int edad) {
        this.nom = nom;
        this.edad = edad;
        this.izq = null;
        this.der = null;
    }

    public String getNom() {
        return nom;
    }

    public int getEdad() {
        return edad;
    }

    public NodoFam getIzq() {
        return izq;
    }

    public void setIzq(NodoFam izq) {
        this.izq = izq;
    }

    public NodoFam getDer() {
        return der;
    }

    public void setDer(NodoFam der) {
        this.der = der;
    }

    public boolean tiene() {
        return izq != null || der != null;
    }

    public String info() {
        return nom + " (" + edad + ")";
    }
}

public class Trabajador {

    private String nom;
    private String cargo;
    private Trabajador[] hijos;
    private int cant;
    private int max;

    public Trabajador(String nom, String cargo, int m) {
        this.nom = nom;
        this.cargo = cargo;
        this.max = m;
        this.hijos = new Trabajador[m];
        this.cant = 0;
    }

    public boolean meter(Trabajador t) {
        if (cant < max) {
            hijos[cant] = t;
            cant++;
            return true;
        }
        return false;
    }

    public String getNom() {
        return nom;
    }

    public String getCargo() {
        return cargo;
    }

    public Trabajador[] getHijos() {
        return hijos;
    }

    public int getCant() {
        return cant;
    }

    public String info() {
        return nom + " (" + cargo + ")";
    }

    public boolean tiene() {
        return cant > 0;
    }
}

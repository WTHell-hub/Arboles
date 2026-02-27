public class ArbolFam {

    private NodoFam inicio;

    public ArbolFam() {
        this.inicio = null;
    }

    public boolean meter(String papa, String hijo, int edad) {

        if (inicio == null) {
            inicio = new NodoFam(hijo, edad);
            return true;
        }

        NodoFam p = buscar(inicio, papa);

        if (p == null) {
            System.out.println("no esta " + papa);
            return false;
        }

        if (p.getIzq() != null && p.getDer() != null) {
            System.out.println(papa + " lleno");
            return false;
        }

        NodoFam nuevo = new NodoFam(hijo, edad);

        if (p.getIzq() == null) {
            p.setIzq(nuevo);
        } else {
            p.setDer(nuevo);
        }

        return true;
    }

    private NodoFam buscar(NodoFam act, String nom) {
        if (act == null) return null;

        if (act.getNom().equals(nom)) return act;

        NodoFam tmp = buscar(act.getIzq(), nom);
        if (tmp != null) return tmp;

        return buscar(act.getDer(), nom);
    }

    public void preRec() {
        if (inicio == null) {
            System.out.println("vacio");
            return;
        }

        LinkedStack<NodoFam> pila = new LinkedStack<>();

        pila.Push(inicio);

        while (!pila.isEmpty()) {
            NodoFam a = pila.Pop();

            if (a.getDer() != null) pila.Push(a.getDer());
            if (a.getIzq() != null) pila.Push(a.getIzq());
        }
    }

    public void ver() {
        verRec(inicio, 0);
    }

    private void verRec(NodoFam n, int lvl) {
        if (n != null) {
            for (int i = 0; i < lvl; i++) System.out.print("  ");
            System.out.println(n.info());

            verRec(n.getIzq(), lvl + 1);
            verRec(n.getDer(), lvl + 1);
        }
    }

    public void buscarYVer(String nom) {
        NodoFam e = buscar(inicio, nom);

        if (e != null) {
            System.out.println("ENCONTRADO:");
            System.out.println("Nom: " + e.getNom());
            System.out.println("Edad: " + e.getEdad());

            if (e.tiene()) {
                System.out.println("hijos:");
                if (e.getIzq() != null) System.out.println(e.getIzq().info());
                if (e.getDer() != null) System.out.println(e.getDer().info());
            } else {
                System.out.println("sin hijos");
            }
        } else {
            System.out.println("no esta " + nom);
        }
    }
}
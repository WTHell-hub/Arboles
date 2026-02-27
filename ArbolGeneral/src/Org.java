public class Org {

    private Trabajador jefe;

    public void setBoss(String n, String c, int m) {
        jefe = new Trabajador(n, c, m);
    }

    public boolean meter(String jefeNom, String nom, String cargo, int m) {
        if (jefe == null) {
            System.out.println("primero jefe");
            return false;
        }

        Trabajador j = buscar(jefe, jefeNom);

        if (j == null) {
            System.out.println("no esta " + jefeNom);
            return false;
        }

        Trabajador nuevo = new Trabajador(nom, cargo, m);

        return j.meter(nuevo);
    }

    private Trabajador buscar(Trabajador act, String nom) {
        if (act == null) return null;

        if (act.getNom().equals(nom)) return act;

        for (int i = 0; i < act.getCant(); i++) {
            Trabajador tmp = buscar(act.getHijos()[i], nom);
            if (tmp != null) return tmp;
        }

        return null;
    }

    public void recorrido() {
        if (jefe == null) {
            System.out.println("vacio");
            return;
        }

        LinkedStack<Trabajador> pila = new LinkedStack<>();
        pila.Push(jefe);

        while (!pila.isEmpty()) {
            Trabajador t = pila.Pop();
            System.out.println(" - " + t.info());

            for (int i = t.getCant() - 1; i >= 0; i--) {
                pila.Push(t.getHijos()[i]);
            }
        }
    }

    public void ver() {
        verRec(jefe, 0);
    }

    private void verRec(Trabajador t, int lvl) {
        if (t != null) {
            for (int i = 0; i < lvl; i++) System.out.print("  ");
            System.out.println(t.info());

            for (int i = 0; i < t.getCant(); i++) {
                verRec(t.getHijos()[i], lvl + 1);
            }
        }
    }

    public void buscarYVer(String nom) {
        Trabajador e = buscar(jefe, nom);

        if (e != null) {
            System.out.println("ENCONTRADO:");
            System.out.println("Nom: " + e.getNom());
            System.out.println("Cargo: " + e.getCargo());

            if (e.tiene()) {
                System.out.println("hijos:");
                for (int i = 0; i < e.getCant(); i++) {
                    System.out.println(" - " + e.getHijos()[i].info());
                }
            } else {
                System.out.println("sin hijos");
            }
        } else {
            System.out.println("no esta " + nom);
        }
    }
}
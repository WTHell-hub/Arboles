public class Empresa {
    public static void main(String[] args) {
        Org org = new Org();

        org.setBoss("x", "boss", 3);

        org.meter("x", "y", "dir1", 2);
        org.meter("x", "z", "dir2", 3);
        org.meter("x", "w", "dir3", 2);

        org.meter("y", "a", "g1", 2);
        org.meter("y", "b", "g2", 2);

        org.meter("z", "c", "g3", 2);
        org.meter("z", "d", "g4", 2);
        org.meter("z", "e", "g5", 1);

        org.meter("w", "f", "g6", 2);
        org.meter("w", "g", "g7", 2);

        org.meter("a", "h", "v1", 0);
        org.meter("a", "i", "v2", 0);

        org.meter("c", "j", "p1", 0);
        org.meter("c", "k", "p2", 0);

        org.meter("f", "l", "a1", 0);
        org.meter("f", "m", "a2", 0);

        System.out.println("todo");
        org.ver();
        System.out.println();

        System.out.println("recorrido");
        org.recorrido();
        System.out.println();

        System.out.println("buscando");
        org.buscarYVer("z");
        org.buscarYVer("h");
        org.buscarYVer("j");
    }
}

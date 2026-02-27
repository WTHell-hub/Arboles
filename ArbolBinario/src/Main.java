public class Main {
    public static void main(String[] args) {

        ArbolFam fam = new ArbolFam();

        fam.meter(null, "a", 70);
        fam.meter("a", "b", 50);
        fam.meter("a", "c", 40);
        fam.meter("a", "d", 35);
        fam.meter("b", "e", 20);
        fam.meter("b", "f", 18);
        fam.meter("c", "g", 15);
        fam.meter("c", "h", 12);
        fam.meter("d", "i", 10);
        fam.meter("e", "j", 3);
        fam.meter("e", "k", 1);

        System.out.println("todo");
        fam.ver();
        System.out.println();

        System.out.println("recorrido");
        fam.preRec();
        System.out.println();

        System.out.println("buscando");
        fam.buscarYVer("b");
        fam.buscarYVer("j");
        fam.buscarYVer("zzz");
    }
}

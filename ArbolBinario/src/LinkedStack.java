public class LinkedStack<E> implements LinkedStackI<E> {

    private Nodo<E> arriba;

    public LinkedStack() {
        this.arriba = null;
    }

    @Override
    public boolean isEmpty() {
        return arriba == null;
    }

    @Override
    public void Push(E x) {
        Nodo<E> n = new Nodo<>(x);
        if (isEmpty()) {
            arriba = n;
        } else {
            n.setNext(arriba);
            arriba = n;
        }
    }

    @Override
    public E Top() {
        if (isEmpty()) return null;
        return arriba.getInfo();
    }

    @Override
    public E Pop() {
        if (isEmpty()) return null;
        E aux = arriba.getInfo();
        arriba = arriba.getNext();
        return aux;
    }
}

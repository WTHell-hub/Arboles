public class LinkedStack<E> {

    private Nodo<E> top;

    public LinkedStack() {
        this.top = null;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public void Push(E x) {
        Nodo<E> n = new Nodo<>(x);
        if (isEmpty()) {
            top = n;
        } else {
            n.setNext(top);
            top = n;
        }
    }

    public E Top() {
        if (isEmpty()) return null;
        return top.getInfo();
    }

    public E Pop() {
        if (isEmpty()) return null;
        E aux = top.getInfo();
        top = top.getNext();
        return aux;
    }
}

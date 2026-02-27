public interface LinkedStackI<E> {
    void Push(E x);
    E Top();
    E Pop();
    boolean isEmpty();
}
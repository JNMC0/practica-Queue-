public interface Queque<T> {
T poll(); //devuelve y quita
 void offer(T data);
 T peek();
 void print();
 boolean isEmpty();
 int size();
}

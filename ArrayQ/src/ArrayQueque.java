public class ArrayQueque<T> implements Queque<T> {
    private Object[] data;
    private int front;
    private int rear;
    private int size;

    public ArrayQueque() {
        this(10);
    }

    public ArrayQueque(int tam) {
        this.data = new Object[tam];
        this.front = 0;
        this.rear = 0;
        this.size = 0;
    }

    @Override
    public T poll() {
        if(isEmpty()) {
            return null;
        }
       
        T result = (T) data[front];
        data[front] = null;
        front = (front + 1) % data.length;
        size--;
        return result;
    }

    @Override
    public void offer(T element) {
        this.data[rear] = element;
        this.rear = (rear + 1) % data.length;
        size++;
    }

    @Override
    public T peek() {
        if(isEmpty()) {
            return null;
        }
      
        T result = (T) data[front];
        return result;
    }

    @Override
    public void print() {
        System.out.print("[");
        for (int i = 0; i < size; i++) {
            System.out.print(data[(front + i) % data.length]);
            if (i < size - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public int size() {
        return this.size;
    }

    public void reverse() {
        
        Object[] stack = new Object[size];
        int top = -1;
        
      
        while (!isEmpty()) {
            stack[++top] = poll();
        }
        
       
        while (top >= 0) {
           
            T element = (T) stack[top--];
            offer(element);
        }
    }
}
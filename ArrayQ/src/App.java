public class App {
    public static void main(String[] args) {
        ArrayQueque<Customer> queue = new ArrayQueque<>();
        
      
        queue.offer(new Customer(1, "Ana"));
        queue.offer(new Customer(2, "Luis"));
        queue.offer(new Customer(3, "Maya"));
        
        System.out.println("Antes de invertir:");
        queue.print();
        int elementosAntes = queue.size();
        System.out.println("Elementos antes = " + elementosAntes);
        
        
        queue.reverse();
        
        System.out.println("Después de invertir:");
        queue.print();
        int elementosDespues = queue.size();
        System.out.println("Elementos después = " + elementosDespues);
    }
}
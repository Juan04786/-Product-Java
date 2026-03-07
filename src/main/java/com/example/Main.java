public class Main {

    public static void main(String[] args) {

        Product product1 = new Product("P123", "Laptop", 1200.0, 50);
        Product product2 = new Product("P456", "Mouse", 25.5, 200);

        product1.setPrice(1150.0);
        product2.setStock(180);

        System.out.println("Product 1 Name: " + product1.getName());
        System.out.println("Product 1 Price: " + product1.getPrice());

        System.out.println("Product 2 Name: " + product2.getName());
        System.out.println("Product 2 Stock: " + product2.getStock());

       
        System.out.println(product1);
        System.out.println(product2);
    }
}
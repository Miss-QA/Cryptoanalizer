package Project1;

public class MainRunner {
    public static void main(String[] args){
        Product laptop = new Product("Laptop Lenovo ThinkPad", 3564.54, 8);
        Product mouse = new Product("mouse MX Master S3", 269.99, 12);
        Product laptopCase = new Product("HP laptop case", 452.65, 4);

        System.out.println("Name: " + laptop.getProductName()+ ", " + "price: " + laptop.getPrice() + ", " + "quantity: " + laptop.getStockQuantity());

        System.out.println("Name: " + mouse.getProductName()+ ", " + "price: " + mouse.getPrice() + ", " + "quantity: " + mouse.getStockQuantity());

        System.out.println("Name: " + laptopCase.getProductName()+ ", " + "price: " + laptopCase.getPrice() + ", " + "quantity: " + laptopCase.getStockQuantity());

        laptopCase.sellProduct(6);
        laptop.sellProduct(2);
        mouse.sellProduct(0);

    }
}

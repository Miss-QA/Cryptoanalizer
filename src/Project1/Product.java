package Project1;

public class Product {
    private String productName;
    private double price;
    private int stockQuantity;

    public Product() {
        this.productName = "Unknown product";
        this.price = 0.0;
        this.stockQuantity = 0;
    }


    public Product(String productName, double price, int stockQuantity) {
        this.productName = productName;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }

    public String getProductName() {
        return productName;
    }

    public double getPrice() {
        return this.price;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(int stockQuantity) {
        if (stockQuantity < 0) {
            System.out.println("The quantity can't be negative.");
        } else {
            this.stockQuantity = stockQuantity;
        }
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public void setPrice(double price) {
        if (price <= 0) {
            System.out.println("The price must be more than zero (0).");
            return;
        } else {
            this.price = price;
        }
    }

    public boolean sellProduct(int quantity) {
        if (quantity <= 0) {
            System.out.println("Quantity for selling should be more than 0(zero).");
            return false;
        }
        if (quantity <= getStockQuantity()) {
            this.stockQuantity-=quantity;
            System.out.println(" The product is sold successfully. Remaining stock: " + this.stockQuantity);
            return true;
        } else {
            System.out.println("The product quantity is not enough on the stockhouse. Available: " + this.stockQuantity);
            return false;
        }
    }
}
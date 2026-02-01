class Product {
    private String productId;
    private String productName;
    private double productPrice;
    public Product(String productId, String productName, double productPrice) {
        this.productId = productId;
        this.productName = productName;
        setProductPrice(productPrice);
    }
    public String getProductId() {
        return productId;
    }
    public String getProductName() {
        return productName;
    }
    public double getProductPrice() {
        return productPrice;
    }
    public void setProductId(String productId) {
        this.productId = productId;
    }
    public void setProductName(String productName) {
        this.productName = productName;
    }
    public void setProductPrice(double productPrice) {
        if (productPrice > 0) {
            this.productPrice = productPrice;
        } else {
            System.out.println("Gia tri khong hop le");
        }
    }
    public void displayInformation() {
        System.out.println("Product Id: " + this.productId);
        System.out.println("Product Name: " + this.productName);
        System.out.println("Product Price: " + this.productPrice);
    }
}
public class Ls3 {
    public static void main(String[] args) {
        Product p1 = new Product("p1", "p1", 100.0);
        p1.displayInformation();
        p1.setProductPrice(-1);
        p1.displayInformation();
        p1.setProductPrice(200);
        p1.displayInformation();
    }
}

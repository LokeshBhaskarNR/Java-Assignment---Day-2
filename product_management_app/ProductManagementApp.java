package product_management_app;
import java.util.*;

public class ProductManagementApp {
	
    public static void main(String[] args) {
    	
        Scanner in = new Scanner(System.in);
        ProductService productService = new ProductServiceImpl();

        while (true) {
            System.out.println("\n--- Product Management Menu ---");
            System.out.println("1. Add Product");
            System.out.println("2. Search Product");
            System.out.println("3. Get All Products");
            System.out.println("4. Update Product");
            System.out.println("5. Delete Product");
            System.out.println("6. Add to Cart");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            try {
            	
                int choice = in.nextInt();
                System.out.println("\n");

                switch (choice) {
                    case 1:
                        System.out.print("Enter Product ID: ");
                        int id = in.nextInt();
                        System.out.print("Enter Product Name: ");
                        String name = in.next();
                        System.out.print("Enter Product Price: ");
                        double price = in.nextDouble();
                        System.out.print("Enter Product Stock: ");
                        int stock = in.nextInt();
                        productService.addProduct(new Product(id, name, price, stock));
                        break;

                    case 2:
                        System.out.print("Enter Product ID: ");
                        int searchId = in.nextInt();
                        Product found = productService.searchProduct(searchId);
                        System.out.println(found != null ? found : "Product not found.");
                        break;

                    case 3:
                        List<Product> products = productService.getAllProducts();
                        if (products.isEmpty()) {
                            System.out.println("No products available.");
                        } else {
                            products.forEach(System.out::println);
                        }
                        break;

                    case 4:
                        System.out.print("Enter Product ID to update: ");
                        int updateId = in.nextInt();
                        System.out.print("Enter New Name: ");
                        String newName = in.next();
                        System.out.print("Enter New Price: ");
                        double newPrice = in.nextDouble();
                        System.out.print("Enter New Stock: ");
                        int newStock = in.nextInt();
                        productService.updateProduct(updateId, newName, newPrice, newStock);
                        break;

                    case 5:
                        System.out.print("Enter Product ID to delete: ");
                        int deleteId = in.nextInt();
                        productService.deleteProduct(deleteId);
                        break;

                    case 6:
                        System.out.print("Enter Product ID to add to cart: ");
                        int cartId = in.nextInt();
                        System.out.print("Enter Quantity: ");
                        int qty = in.nextInt();
                        productService.addToCart(cartId, qty);
                        break;

                    case 7:
                        System.out.println("Exiting... Thank you!");
                        in.close();
                        return;

                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter numbers where required.");
                in.next(); 
            }
        }
    }
}

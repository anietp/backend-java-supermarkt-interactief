package supermarket;

import java.util.ArrayList;
import java.util.List;

public class SuperMarket {
    private List<Product> products;
    private String name;

    public SuperMarket(String name, List<Product> products) {
        this.name = name;
        if (products != null) {
            this.products = products;
        } else {
            this.products = new ArrayList<>();
        }
    }

    public void buyItem(Product product, int amount) {
      if (amount <= product.getAmount()) {
        double total = amount * product.getPrice();
        product.setAmount(product.getAmount() - amount);
          System.out.println("You bought " + amount + " " + product.getName() + " for " + total + " euro");
      } else {
          System.out.println("You cannot buy " + amount + " " + product.getName() + ", we only have " + product.getAmount() + " " + product.getName() + " in stock.");
      }
    }

    public void restockItem(String productName, int amount) {
        for (int i = 0; i < this.products.size(); i++) {
            Product product = getProducts().get(i);

            if (product.getName().equalsIgnoreCase(productName)) {
                int inStock = product.getAmount();
                product.setAmount(inStock + amount);
                System.out.println(product.getName() + " restocked. Now we got " + product.getAmount() + " items in stock");
                return;
            }
        }

        System.out.println("No product found");
    }

    public List<Product> getProducts() {
        return products;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "SuperMarket{" +
                "products=" + products +
                ", name='" + name + '\'' +
                '}';
    }
}

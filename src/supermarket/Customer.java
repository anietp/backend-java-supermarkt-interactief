package supermarket;

public class Customer {
    private String name;
    private SuperMarket superMarket;

    public Customer(String name) {
        this.name = name;
    }
    public void goToSuperMarket(SuperMarket superMarket) {
        this.superMarket = superMarket;
    }

    public void buyItem(String productName, int amount) {
        if(superMarket == null){
            System.out.println("Select a supermarket to go to first");
            return;
        }

        for (int i = 0; i < superMarket.getProducts().size(); i++) {
            Product product = superMarket.getProducts().get(i);

            if (product.getName().equalsIgnoreCase(productName)) {
                superMarket.buyItem(product, amount);
                return;
            }

        }

        System.out.println(superMarket.getName() + " does not sell " + productName);

    }

    public SuperMarket getSuperMarket() {
        return superMarket;
    }

    public void setSuperMarket(SuperMarket superMarket) {
        this.superMarket = superMarket;
    }
}

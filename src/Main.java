import supermarket.Customer;
import supermarket.Product;
import supermarket.SuperMarket;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Product> productsHalbertEijn = new ArrayList<>();
        productsHalbertEijn.add(new Product("Wit brood", 1.20, 15));
        productsHalbertEijn.add(new Product("Zuurdezem brood", 3.20, 15));
        productsHalbertEijn.add(new Product("Bruin brood", 1.00, 15));
        productsHalbertEijn.add(new Product("Tosti brood", 2.00, 15));

        List<Product> productsDumbo = new ArrayList<>();
        productsDumbo.add(new Product("Appel", 0.25, 100));
        productsDumbo.add(new Product("Citroen", 0.90, 100));
        productsDumbo.add(new Product("Peer", 0.35, 100));
        productsDumbo.add(new Product("Kiwi", 0.50, 100));

        List<Product> productsCaldi = new ArrayList<>();
        productsCaldi.add(new Product("Blauwe kaas", 4.50, 10));
        productsCaldi.add(new Product("Smeerkaas", 1.50, 10));
        productsCaldi.add(new Product("Brie", 3.50, 10));
        productsCaldi.add(new Product("Oude kaas", 6.50, 10));

        Map<String, SuperMarket> superMarkts = new HashMap<>();
        superMarkts.put("halbert eijn", new SuperMarket("Halbert Eijn", productsHalbertEijn));
        superMarkts.put("dumbo", new SuperMarket("Dumbo", productsDumbo));
        superMarkts.put("caldi", new SuperMarket("Caldi", productsCaldi));

        Customer customer = new Customer("John Doe");

        Scanner sc = new Scanner(System.in);

        while(true) {
            System.out.println("What do you want to do?");
            System.out.println("1 - Pick a supermarket");
            System.out.println("2 - Buy a product");
            System.out.println("3 - Restock a product");
            System.out.println("4 - Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch(choice) {
                case 1:
                    SuperMarket superMarketChoice = chooseSuperMarket(sc, superMarkts, "Which supermarket do you want to go to?", customer.getSuperMarket());

                    customer.goToSuperMarket(superMarketChoice);
                    break;
                case 2:
                    if(customer.getSuperMarket() == null) {
                        System.out.println("Pick a supermarket first.");
                        break;
                    }

                    System.out.println("Which product do you want to buy from " + customer.getSuperMarket().getName() + "?");
                    String chosenProduct = sc.nextLine();
                    System.out.println("How many do you want to buy?");
                    int chosenAmount = sc.nextInt();
                    sc.nextLine();

                    customer.buyItem(chosenProduct, chosenAmount);
                    break;
                case 3:
                    superMarketChoice = chooseSuperMarket(sc, superMarkts, "Which supermarket do you want to restock?", new SuperMarket("Fake", null));

                    System.out.println("Which product do you want to restock in " + superMarketChoice.getName() + "?");
                    chosenProduct = sc.nextLine();

                    System.out.println("How many do you want to add?");
                    chosenAmount = sc.nextInt();
                    sc.nextLine();

                    superMarketChoice.restockItem(chosenProduct, chosenAmount);
                    break;
                case 4:
                    System.out.println("Exit - Bye");
                    return;
                default:
                    System.out.println("Wrong input");
                    break;
            }
        }

    }

    private static SuperMarket chooseSuperMarket(
            Scanner sc, Map<String,
            SuperMarket> superMarkts,
            String question,
            SuperMarket defaultSuperMarket
    ) {
        System.out.println(question);
        System.out.println("Pick one of the following:");
        System.out.println("- Halbert Eijn");
        System.out.println("- Dumbo");
        System.out.println("- Caldi");
        String choice = sc.nextLine().toLowerCase();
        return superMarkts.getOrDefault(choice, defaultSuperMarket);
    }
}
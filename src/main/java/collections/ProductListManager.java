package collections;

import java.util.ArrayList;
import java.util.List;

public class ProductListManager {
	List<String> products = new ArrayList<>();

    public void addProduct(String product) {
        products.add(product);
    }

    public void removeProduct(String product) {
        products.remove(product);
    }

    public void showAllProducts() {
        for(String p : products) {
            System.out.println(p);
        }
    }

}

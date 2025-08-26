package vendingMachine;

import java.util.HashMap;
import java.util.Map;

public class Inventory {
	
	private Map<Product,Integer> products;
	

	public Inventory() {
		this.products = new HashMap<>();
	}

	public void addProduct(Product product, int quantity) {
        products.put(product, products.getOrDefault(product, 0) + quantity);
    }

    public boolean isAvailable(Product product) {
        return products.getOrDefault(product, 0) > 0;
    }

    public void dispenseProduct(Product product) {
        if (isAvailable(product)) {
            products.put(product, products.get(product) - 1);
        }
    }
	

}

package vendingMachine;

public class IdleState implements VendingMachineState {
	private VendingMachine vendingMachine;

	public IdleState(VendingMachine vendingMachine) {
		this.vendingMachine = vendingMachine;
	}

	// In idle state product can be selected and change state to ready state
	@Override
	public void selectProduct(Product product) {
		if (vendingMachine.getInventory().isAvailable(product)) {
			vendingMachine.setSelectedProduct(product);
			vendingMachine.setVendingMachineState(new ReadyState(vendingMachine));
			System.out.println("Product selected: " + product.getName());
		} else {
			System.out.println("Product not available: " + product.getName());
		}
	}

	@Override
	public void insertCoin(Coin coin) {
		System.out.println("select product first");
	}

	@Override
	public void insertNote(Note note) {
		System.out.println("select product first");
	}

	@Override
	public void dispenseProduct() {
		System.out.println("select product first");
	}

}

package vendingMachine;

public class DispenseState implements VendingMachineState {
	private VendingMachine vendingMachine;

	public DispenseState(VendingMachine vendingMachine) {
		this.vendingMachine = vendingMachine;
	}

	@Override
	public void selectProduct(Product product) {
		System.out.println("Product is being dispensed.");
	}

	@Override
	public void insertCoin(Coin coin) {
		System.out.println("Product is being dispensed.");
	}

	@Override
	public void insertNote(Note note) {
		System.out.println("Product is being dispensed.");
	}

	@Override
	public void dispenseProduct() {
		Product product = vendingMachine.getSelectedProduct();
		vendingMachine.getInventory().dispenseProduct(product);
		System.out.println("Product dispensed: " + product.getName());

		double change = vendingMachine.getTotalPayment() - product.getPrice();
		if (change > 0) {
			System.out.println("Change returned: " + change);
		}

		vendingMachine.resetPayment();
		vendingMachine.setSelectedProduct(null);
		vendingMachine.setVendingMachineState(new IdleState(vendingMachine));
	}
}

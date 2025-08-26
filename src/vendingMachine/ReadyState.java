package vendingMachine;

public class ReadyState implements VendingMachineState {

	private VendingMachine vendingMachine;

	public ReadyState(VendingMachine vendingMachine) {
		this.vendingMachine = vendingMachine;
	}

	@Override
	public void selectProduct(Product product) {
		System.out.println("Product already selected.");
	}

	@Override
	public void insertCoin(Coin coin) {
		vendingMachine.addPayment(coin.getValue());
		System.out.println("Coin inserted: " + coin.getValue());
		checkPayment();
	}

	@Override
	public void insertNote(Note note) {
		vendingMachine.addPayment(note.getValue());
		System.out.println("Note inserted: " + note.getValue());
		checkPayment();
	}

	@Override
	public void dispenseProduct() {
		System.out.println("Please make payment first.");
	}

	private void checkPayment() {
		if (vendingMachine.getTotalPayment() >= vendingMachine.getSelectedProduct().getPrice()) {
			vendingMachine.setVendingMachineState(new DispenseState(vendingMachine));
		} else {
			double remaining = vendingMachine.getSelectedProduct().getPrice() - vendingMachine.getTotalPayment();
			System.out.println("Insufficient payment. Please insert " + remaining + " more.");
		}
	}

}

package vendingMachine;

public class VendingMachine {
	private static VendingMachine vendingMachine;
	private Inventory inventory;
	private Product selectedProduct;
	private VendingMachineState vendingMachineState;
	private double totalPayment;

	private VendingMachine() {
		inventory = new Inventory();
		vendingMachineState = new IdleState(this);
		totalPayment = 0.0;
	}

	public static VendingMachine getInstance() {
		if (vendingMachine == null) {
			vendingMachine = new VendingMachine();
		}
		return vendingMachine;
	}

	public static VendingMachine getVendingMachine() {
		return vendingMachine;
	}

	public static void setVendingMachine(VendingMachine vendingMachine) {
		VendingMachine.vendingMachine = vendingMachine;
	}

	public Inventory getInventory() {
		return inventory;
	}

	public void setInventory(Inventory inventory) {
		this.inventory = inventory;
	}

	public Product getSelectedProduct() {
		return selectedProduct;
	}

	public void setSelectedProduct(Product product) {
		this.selectedProduct = product;
	}

	public VendingMachineState getVendingMachineState() {
		return vendingMachineState;
	}

	public void setVendingMachineState(VendingMachineState vendingMachineState) {
		this.vendingMachineState = vendingMachineState;
	}

	public double getTotalPayment() {
		return totalPayment;
	}

	public void addPayment(double payment) {
		this.totalPayment = this.totalPayment + payment;
	}

	public void resetPayment() {
		this.totalPayment = 0.0;
	}

	public void selectProduct(Product product) {
		vendingMachineState.selectProduct(product);
	}

	public void insertCoin(Coin coin) {
		vendingMachineState.insertCoin(coin);
	}

	public void insertNote(Note note) {
		vendingMachineState.insertNote(note);
	}

	public void dispenseProduct() {
		vendingMachineState.dispenseProduct();
	}

}

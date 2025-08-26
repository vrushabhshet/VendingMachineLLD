package vendingMachine;

public class VendingMachineDemo {
	public static void main(String[] args) {
		VendingMachine vendingMachine = VendingMachine.getInstance();

		Product coke = new Product("Coke", 1.6);
		vendingMachine.getInventory().addProduct(coke, 5);

		vendingMachine.selectProduct(coke);
		vendingMachine.insertCoin(Coin.QUARTER);
		vendingMachine.insertCoin(Coin.QUARTER);
		vendingMachine.insertNote(Note.ONE);
		vendingMachine.dispenseProduct();

		vendingMachine.insertCoin(Coin.DIME); // Should fail - no product selected
	}
}

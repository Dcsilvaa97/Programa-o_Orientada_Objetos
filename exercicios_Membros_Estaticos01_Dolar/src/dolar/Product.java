package dolar;

public class Product {
	public double dolar;
	public double quantity;
	public double currencyConverter() {
		return dolar * quantity * 1.06;
	}
}

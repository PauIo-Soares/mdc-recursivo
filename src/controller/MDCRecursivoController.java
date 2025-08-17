package controller;

public class MDCRecursivoController {

	public MDCRecursivoController() {
		super();
	}

	public int calcularMDC(int x, int y) {
		if (x == y) {
			return x;
		} else if (x > y) {
			return calcularMDC(x - y, y);
		} else {
			return calcularMDC(y, x);
		}
	}
}
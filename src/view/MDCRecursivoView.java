package view;

import controller.MDCRecursivoController;

public class MDCRecursivoView {

	public static void main(String[] args) {
		int x = 12, y = 0;
		if (x > 0 && y > 0) {
			MDCRecursivoController mdcRecursivo = new MDCRecursivoController();
			System.out.println(mdcRecursivo.calcularMDC(x, y));
		} else {
			System.out.println("Digite dois números inteiros e positivos");
		}
	}
}
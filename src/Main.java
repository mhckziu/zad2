public class Main {
	
	public static void main(String[] a) {
		//Zadanie 1
		System.out.println("Zad: 1");
		Auto a1 = new Auto("Ford", "Toyota", 2137);
		a1.disInfo();
		Auto a2 = new Auto("Audi", "bwm", 2000);
		a2.disInfo();
		System.out.println("===================================");		
		
	
		System.out.println("Zad: 2");
		KB konto = new KB();
		konto.wplac(237.99);
		konto.wyplac(35.55);
		konto.getSaldo();
		System.out.println("===================================");	
	
	}
	
	
}

class Auto {

private String model;
private String marka;
private int rok;

	public Auto(String mo, String ma, int r) {
	
	model = mo;
	marka = ma;
	rok = r;
	
	
	}

	public void disInfo() {
		System.out.println("marka: " + marka + "; model: " + model + "; rok: " + rok);
		}
}

class KB {

private double saldo;

public KB() {saldo = 0;}

public void wplac(double x) {
	 saldo += x;
}


public void wyplac(double x) {
	 saldo -= x;
}

public void getSaldo() {
System.out.println("Salde: " + saldo);
}

}

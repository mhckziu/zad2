public class Main {
	
	public static void main(String[] a) {
		//Zadanie 1
		System.out.println("Zad: 1");
		Auto a1 = new Auto("Ford", "Toyota", 2137);
		a1.disInfo();
		Auto a2 = new Auto("Audi", "bwm", 2000);
		a2.disInfo();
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

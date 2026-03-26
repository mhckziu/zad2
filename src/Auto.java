public class Auto {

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




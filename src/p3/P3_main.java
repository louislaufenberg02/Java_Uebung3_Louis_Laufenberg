package p3;

public class P3_main {
	public static void main(String[] args) {
		int zahl = 7;
		
		System.out.println("Betrag: " + zahl);
		
		System.out.println("Quadrat: " + zahl * zahl);
		
		if(zahl % 2 == 0) {
			System.out.println("Die Zahl ist gerade");
		}
		else {
			System.out.println("Die Zahl ist ungerade");
		}
	}
}

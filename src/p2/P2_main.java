package p2;

public class P2_main {
	public static void main(String[] args) {
		int a = 100, b = 100, c = 1, d = 250;
		
		int count = 0;
		
		if(a == b) { //E1
			count++;
		}
		if(a == b | a == c) { //E2
			count++;
		}
		if(a + b >= c) { //E3
			count++;
		}
		if(a + b + c >= 100) { //E4
			count++;
		}
		
		d = count;
		
		System.out.println("Die Anzahl der erfüllten Eigenschaft beträgt: " + d);
	}
}

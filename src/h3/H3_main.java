package h3;

public class H3_main {
	public static void main(String[] args) {
		int max = 100, fix = 50, wartend = 80 ;
		boolean istVoll = false;
		
		int wartendOriginalwert = wartend;
		
		wartend = wartend - max + fix;
		if(wartend < 0) {
			wartend = 0;
		}
	    
		fix += wartendOriginalwert;
		if(fix > max) {
			fix = max;
		}
		
		if(fix >= max) {
			istVoll = true;
		}
		else {
			istVoll = false;
		}
		
		System.out.println("istVoll: " + istVoll);
		System.out.println("max: " + max);
		System.out.println("fix: " + fix);
		System.out.println("wartend " + wartend);
	}
}

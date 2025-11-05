package h3;

public class H3_main {
	public static void main(String args[]) {
		int fix = 6;
		int max = 7;
		int wartend =67;
		boolean istVoll = false;
		
		if ((fix<max)| (wartend > 0)) {
			int wartend2 = wartend;
			wartend = wartend - (max-fix);
			fix = fix +(wartend2 - wartend);
		}
		if (fix == max) {
			istVoll = true;
			
		}
		
	}

}

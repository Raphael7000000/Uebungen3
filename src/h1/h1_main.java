package h1;

public class h1_main {
	public static void main(String args[]) {
		double guthaben = 6767;
		double monEingang = 67;
		int rating = 0;
		boolean warnhinweis = false;
		boolean negativ = false;
		
		if (guthaben<0) {
			negativ = true;
		}
		if (guthaben>0) {
		rating = rating +3;
	
		}
		if (guthaben==0) {
			rating = rating +2;
		
		}
		if ((guthaben<0)&(monEingang < guthaben)) {
			rating = rating -1;
			
		}
		if ((guthaben<0)&(monEingang < guthaben)&(rating < 0)) {
	       warnhinweis = true;
			
		}
		
	}

}

public class Nurislam2 {
	public static void main(String[] args) {

		String slovo = "HelLO worLD";
		String ans = "";

		for (int i=0;i<slovo.length();i++) {
			if (slovo.charAt(i)>= 'A'&& slovo.charAt(i)<='Z') {
				ans = ans + (char)(slovo.charAt(i) + 32);
				
			} 
			else { 
				ans = ans + (slovo.charAt(i));

			}
			
		}
		System.out.println(ans);


		
		
	}

}
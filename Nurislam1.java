public class Nurislam1 {
	public static void main(String arg[]){
		String name = "Hello_my_name_is_Nurislam";
		char[] symbol = new char[name.length()];

		for ( int i = 0;i<name.length();i++) {
			symbol[i] = name.charAt(i);
			
		}

		for (int i = 0; i<name.length();i++){
			if (symbol[i] == '_') {
				symbol[i] = ' ';
				
			}
		}

		for ( int i = 0; i<name.length(); i++){
			System.out.print(symbol[i]);
		}
		System.out.println();
	}
}
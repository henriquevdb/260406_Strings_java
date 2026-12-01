
public class at5 {
	
	public static void main(String[] args) {
		
		String palavra = new String("");
		String inversa = new String("");
		palavra = "javascript";
		inversa = "";
		int i, j;
		
		for(i=0;i<palavra.length();i++) {
			System.out.print(palavra.charAt(i));
			if(i < palavra.length()-1) {
				System.out.print(", ");
			}
			}
		System.out.print("\n");
		
		
		for(j=palavra.length() - 1;j>=0;j--) {
			inversa += palavra.charAt(j); 
		}
		System.out.print(inversa);
		
		
		System.out.print("\n");
        i = 0;
        
		while (i < palavra.length()) {
            int fim = i + 3;

            if (fim > palavra.length()) {
                fim = palavra.length();
            }

            System.out.print(palavra.substring(i, fim));
            
            if (fim < palavra.length()) {
                System.out.print(", ");
            }

            i += 3;
        }
	}
	
}


public class Lab12Prob02 {

	public static void main(String[] args) {
		
		System.out.println(reverseString("abc"));
		
	}
	
	public static String reverseString(String str) {
		if (str.length() == 1) {
			return str;
		} else {
			return str.substring(str.length() - 1) + reverseString(str.substring(0, str.length() - 1));
		}
	}

}

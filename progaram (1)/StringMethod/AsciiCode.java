public class AsciiCode{
	
	public static void main(String args[]){
		String a=args[0];
		//char c=Character.parseChar(a); get error
		
		char c=a.charAt(0);
		System.out.println("character is : "+c);
		int asciiCode=(int)c;
		System.out.println("Ascii code of "+c+" this character is : "+asciiCode);
		// int code='a';  also
		// System.out.println(code);
	}
}
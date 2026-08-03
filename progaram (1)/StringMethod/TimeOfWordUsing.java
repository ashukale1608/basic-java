import java.util.*;
class TimeOfWordUsing{	
	// int countOfWord(String str){
	// 	int count=0;
	// 	for(int a=0;a<str.length();a++){
	// 		for(int b=a+1;b<a;b++){
	// 			String tem =str.substring(a,b);
	// 			System.out.println(tem);
	// 			if(tem.equals(str.indexOf("java"))){
	// 				count++;

	// 			}
	// 		}
	// 	}		
	// 	return count;
	// }
	
	public static void main(String args[]){
		String str="I am Indian . i like java . And i am BCA studend too . Now i am working on java. java is so popular language in the word. Now java has most dimand in the carant job marcet . java has so many fuature.";
		int count=0;
		System.out.println(str.length());
		for(int a=0;a<str.length();a++){
			for(int b=a+1;b>str.length();b++){
				String tem =str.substring(a,b);
			    System.out.println(tem);

				if(tem.equals(str.indexOf("java"))){
					count++;

				}
			}
		}
		System.out.println(count);	
	}
}

public class Trangal{
	public static void main(String args[]){
		Patern p=new Patern();
		p.star(5);
		
	}
}
class Patern{
	void star(int count){
		for(int a=0;a<count;a++){
			// for(int c=0;c<=count-a;c++){
			for(int c=count;c>a;c--){
				System.out.print(" ");
			}
			for(int b=0;b<=a;b++){
				System.out.print(" *");
			}
			
			System.out.println();
		}
	}
}
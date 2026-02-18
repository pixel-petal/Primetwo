import java.util.*;
public class Primetwo{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		int x=sc.nextInt();
		int c=0;
		for(int i=0;i*i<=x;i++){
			if(n%i==0){
				c++;
				if(n%i!=i){
					c++;
				}
			}
			if(c==2){
				System.out.println("Prime");
			}else{
				System.out.println("Not Prime");
			}
		}
	}
}
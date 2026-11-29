public class Multithread extends Thread{
public void run(){
for(int i=0;i<=5;i++){
	System.out.println(i);
	}
}
public static void main(String[] args){
	
	Multithread M=new Multithread();
	M.start();



}
}
public class Multithread1 implements Runnable{
	 public void   run(){
	System.out.println("JJMCOE");
}
public static void main (String[] args){

Multithread1 M=new Multithread1();
Thread t=new Thread(M);
	t.start();
}
}
	
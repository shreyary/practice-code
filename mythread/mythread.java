package mythread ;
class mythread1 implements Runnable{
    public void run(){
    System.out.println("hello Shreya");
    }}
    class mythread2 implements Runnable{
    public void run(){
    System.out.println("hello from thread");
    }}
    public class mythread  {
      public static void main(String[] args) {
     
     mythread1 bullet= new mythread1();
     Thread gun=new Thread(bullet);
    
     mythread2 b1= new mythread2();
     Thread g1=new Thread(b1);
     g1.start();
     gun.start();
      }
    }

import java.util.*;

class MyThread1 extends Thread{
    public void run(){
        for(int i =0;i<5;i++){
            System.out.println("running");
            try {
                Thread.sleep(20);
            } catch (InterruptedException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        }
    }

}
class MyThread2 extends Thread{
    public void run(){
        for(int i =0;i<5;i++){
            System.out.println("second running");
            try {
                Thread.sleep(20);
            } catch (InterruptedException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        }
    }

}







class Sample{
    public static void main(String args[]){
        MyThread1 obj1=new MyThread1();
        obj1.start();
        MyThread2 obj2=new MyThread2();
        obj2.start();

    }
}

class MyThread1 implements Runnable{
    public void run(){
        for(int i=0;i<5;i++){
            System.out.println("running");
            try {
                Thread.sleep(20);
            } catch (InterruptedException ex) {
            }
        }
    }
    
}
class MyThread2 implements Runnable{
    public void run(){
        for(int i=0;i<5;i++){
            try {
                System.out.println("second thread running");
                Thread.sleep(20);
            } catch (InterruptedException ex) {
            }
        }
    }
    
}






public class RunnableInterface {
    public static void main(String args[]){
        MyThread1 obj1=new MyThread1();
        MyThread2 obj2=new MyThread2();
        Thread t1=new Thread(obj1);
        Thread t2=new Thread(obj2);
        t1.start();
        t2.start();

    }
    
}

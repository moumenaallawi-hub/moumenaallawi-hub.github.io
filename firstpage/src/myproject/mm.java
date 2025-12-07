
class Counter implements Runnable {
    int val=0;
public void increment(){
    val=val+1;
}
public void run(){
    for (int i=0;i<100;i++){
        increment();
        try{
            Thread.sleep(1000);
        }catch(Exception e){}
    }
}
    
}
public class mm {

    public static void main (String[]args)
    {
    Counter c= new Counter();
    Thread t1 =new Thread(c);
     Thread t2 =new Thread(c);
     t1.start();
     t2.start();
     try{
        t1.join();
        t2.join();//ما لازم حطها لانو هي لتسكير الثريد مشان يبلش يلي بعدها و هي مافي بعدها فما بدنا ياها
     }catch(Exception e) {}
     System.out.println("final value="+c.val);

    }

    }
   

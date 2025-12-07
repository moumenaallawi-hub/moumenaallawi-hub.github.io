
//import java.util.Scanner;

import java.util.Random;

public class test{
    public static void main(String[] args) { /* 
Scanner in = new Scanner(System.in);
System.out.println("enter day number :");
int day = in . nextInt();
switch (day) {
    case 1:
    case 2:
    case 3:
    case 4: 
    case 5:
    System.out.println("weekday");
    break;
    case 6:
    case 7:
    System.out.println("weekend");
    break;

        default:
        System.out.println("not an option");
}    

in.close(); */
/*for(int i=1; i<=2; i++){
    System.out.println("outer loop #1#"+" i="+i);
    for(int j=1; j<=3; j++){
        System.out.println("nested loop #2#"+" j="+j+" i="+i);
       for(int k=1; k<=2; k++){
          System.out.println("nesteds loop #3#"+" j="+j+" i="+i+" k="+k);
}System.out.println("");
}System.out.println("");
    }*/

Random rand = new Random();
Thread intTask=new Thread(()-> {
    
        for (int i = 0; i<10;i++){
int num = rand.nextInt(100);
System.out.println("integer task:"+num);
try{
    Thread.sleep(1000);

}catch(Exception e){
 
}
        }
    
});

Thread doubleTask=new Thread(()-> {
  for(int i=0;i<10;i++){
        double num= rand.nextDouble();
       System.out.println("double task:"+num);
       try{
        Thread.sleep(1000);

}catch(Exception e){
   
}
       
  }
    });
    intTask.start();
    try{
        intTask.join();
    }catch(Exception e){}
    
    doubleTask.start();
}


    }


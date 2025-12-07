/*import java.util.Scanner;

public class App {

    static int min(int n1 , int n2 , int n3) {
int minNumber=n1;
if (minNumber>n2) {
    minNumber=n2;
    }
    if (minNumber>n3) {
        minNumber=n3;
         }
         return minNumber;
    }

    public static void main(String[] args)  {
        Scanner in=new Scanner(System.in);
        int x,y,z;
        System.out.println("enter num 1:");
        x = in.nextInt();
        System.out.println("enter num 2:");
        y = in.nextInt();
        System.out.println("enter num 3:");
        z = in.nextInt();

 System.out.println("The min Number is: "+min(x, y, z));

   in.close(); 
}
}*/



/*public class App {
static float order(float total){
    return total;
}
static float order(float total, int deliveryCosts){
    return total + deliveryCosts;
}
static float order(float total, int deliveryCosts, String discountCode){
    return total + deliveryCosts - 2;}

    public static void main(String[] args) {
      System.out.println(order(15,3,"hicode"));
    }
}*/

public class App {
    static int fact (int n){
    if(n==1 || n==0)    
      return n;
    else
        return n*fact(n-1);
    }
    public static void main(String[] args) {
      System.out.println( "fact"+ fact(5));
    }
}





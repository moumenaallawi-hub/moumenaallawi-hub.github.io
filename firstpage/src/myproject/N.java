/*public class N {
    public static void main(String[] args){
    int count = 1;
while (count++ <=5) {
    System.out.println("moumena allawi#"+count);
    //++count;
    
}
System.out.println("count="+count);
} 
}
*/

/*import java.util.Scanner;

public class N {
    public static void main(String[] args){
 char letter = 'a';
 int c=0;
 Scanner in = new Scanner(System.in);
 boolean flag=true;
 while (flag) {
    letter= in.next().charAt(0);
    c++;
    if (letter=='q') {
        flag=false;
    }
 }    System.out.println("counte="+c);

   in.close();
    }
}
    */

    /*import java.util.Scanner;

public class N {
    public static void main(String[] args){
        Scanner in= new Scanner(System.in);
        char letter;
        int c=0;
        do{ 
            letter=in.next().charAt(0);
            if (letter!='q') {
                
            }
            c++;
        }while (letter!='q'); 

        System.out.println("count="+c);
   }


}  */

/*import java.util.Scanner;

public class N {
    public static void main(String[] args){
System.out.println("press any key:");
Scanner in = new Scanner(System.in);
int n1,n2;
char c;
do{
System.out.println("enter n1:");
n1=in.nextInt();    
System.out.println("enter n2:");    
n2=in.nextInt();   
System.out.println("enter one of these operators "); 
System.out.println("(*) -> mult");
System.out.println("(/) -> div");
System.out.println("(%) -> rem");
System.out.println("(+) -> add");
System.out.println("(-) -> sub");
System.out.println("or press q  to exit");
 

c=in.next().charAt(0);
switch (c) {
    case '*':
        System.out.println("res="+(n1*n2));
        break;
    case '/':
        System.out.println("res="+(n1/n2));
        break;

    case '%':
        System.out.println("res="+(n1%n2));
        break;
    case '+':
        System.out.println("res="+(n1+n2));
        break;
    case '-':
        System.out.println("res="+(n1-n2));
        break;        
   
}
}while(c!='q');
System.out.println("end of program");
    }
}
*/

/*public class N {
    public static void main(String[] args){
     // int c; 
    for(int i=0,j=5;i<6 && j>=0;i++,j--)
        System.out.println("i= "+i+"\t"+"j= "+j);
    }
}*/
 public class N {
 public static void fun(){
    System.out.println("m");
    System.out.println("a");
    System.out.println("s");
    System.out.println("f");
    System.out.println("g");

 }
   public static void main(String []args ) {

fun();


   }
 }
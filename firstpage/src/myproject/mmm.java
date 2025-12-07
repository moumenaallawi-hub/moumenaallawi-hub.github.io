
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

class IHE extends Exception{
    public IHE(String message) {
        super(message);
    }
} 


public class mmm {
    public static void main (String[]args){
        Scanner input= new Scanner(System.in);
        System.out.println("chose num");
        System.out.println("1 for dis");
        System.out.println("2 for reading files");
        System.out.println("3 for weight");

        int choice= input.nextInt();
        switch  (choice) {

            case 1 :
            try{
                        System.out.println("enter num 1");
                        double a = input.nextDouble();

                         System.out.println("enter num 2");
                        double b = input.nextDouble();

                    double result=Divide(a,b);
                  System.out.println("result div ="+result);
      
            }catch (ArithmeticException e){
                
             System.out.println("error it is 0");
             
            }
                
                break;
                case 2 :
                input.nextLine();
                 System.out.println("enter name of file");

                 String filename =   input.nextLine();
                 try{
                    readfile(filename);

                 }catch(FileNotFoundException e) {
                    System.out.println("error:file not found");
                 }
                 break;

                 case 3 :
                 System.out.println("enter your height:");
                String height = input.nextLine();
                double idealWeight=
                calculateldealWeight(height);
                System.out.println("perfect weight is :" +idealWeight + "kg");
                 break;


            default:
              System.out.println("wrong choice");

        }
         input.close();
    }
private static double calculateldealWeight(String height) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'calculateldealWeight'");
    }
private static double Divide(double a, double b) {
       
        throw new UnsupportedOperationException("Unimplemented method 'Divide'");
    }
public static void readfile(String fileName) throws FileNotFoundException{
    File file = new File(fileName);
    Scanner fileReader = new Scanner(file);
   System.out.println("file content");
   while (fileReader.hasNextLine()) {
     System.out.println(fileReader.nextLine());

    
   }
   fileReader.close();

}
public static double calculateldealWeight(int height) throws IHE {
         if (height<=0 || height>300) {
            
            throw new IHE("the height is wrong");
         }    
         return height-110;
    }
}

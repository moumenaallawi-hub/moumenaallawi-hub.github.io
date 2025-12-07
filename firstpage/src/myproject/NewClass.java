

//import java . util. Scanner;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileTime;
import java.util.Scanner;

public class NewClass{

    public static void main(String[] args){
Scanner in = new Scanner(System.in);
try{
System.out.println("enter file name :");
String fileName = in.nextLine();
Path path=Paths.get(fileName);
System.out.println("file contact");
BufferedReader reader= new BufferedReader(new FileReader(fileName));// البفر من اجل التخزين المؤقت 
String line;
while ((line = reader .readLine())!=null) {// يقرا كل شي لحتى يوصل ل نل
    System.out.println(line);
    
}
reader.close();



BasicFileAttributes attrs=Files.readAttributes(path,BasicFileAttributes.class);// يطلب من النظام ارجاع الخصائص الاساسية 
long size= attrs.size();
FileTime lastModified= attrs.lastModifiedTime();
FileTime creationTime= attrs.creationTime();

System.out.println("file info");
System.out.println("file size"+size+"bytes");
System.out.println("last modified"+lastModified);
System.out.println("creation time"+creationTime);

String detailFileNme="detail.txt";//اذا لم احدد مسار سينشا في نفس مجلد تشغيل البرنامج
PrintWriter writer=new PrintWriter(new FileWriter(detailFileNme));// اذا كان موجود بيكتب فوقو و اذا موجود بأنشؤو
writer.println("file name :"+fileName);
writer.println("file size"+size+"bytes");
writer.println("last modified"+lastModified);
writer.println("creation time"+creationTime);
writer.close();


System.out.println(" file contant detail.txt");
BufferedReader detailReader=new BufferedReader(new FileReader(detailFileNme));
String dline;
while ((dline=detailReader.readLine())!=null) {
    System.out.println(dline);
    
}detailReader.close();

}catch(IOException e){
    System.out.println("error"+e.getMessage());
}




    //function to calculate sum of two numbers
   /*  static int sumTwoNumbers (int n1 , int n2 ){
 int sum=n1+n2;

return sum;

    }
public static void main(String[] args){

     System.out.println(sumTwoNumbers(5, 5));*/

/*int mark;
Scanner in = new Scanner(System.in);
System.out.println("enter number:");
mark= in.nextInt();
if(mark>=90 && mark<=100)
System.out.println("A");
else if (mark>=80 && mark<=100) 
System.out.println("B");
else if (mark>=70 && mark<=100)
System.out.println("C");
else if (mark>=60 && mark<=100) 
System.out.println("D");
else
System.out.println("fail");
in.close();*/

/*  System.out.println("test yourself:");
    System.out.println("what is '5+10/2*10=?' ");
    float userAnswer,theCorrectAnswer=55;
    boolean questionAnswer=false;

    for(int i=1; i<=3 ;i++){
        userAnswer=in.nextFloat();
        if(userAnswer== theCorrectAnswer){
            questionAnswer=true;
            break;

        }else if(userAnswer != theCorrectAnswer){
            if (i==3) {
                continue;
            }
            System.out.println("chance#"+(i+1)+ " : ");
          //  continue;
        }

    }
    if(questionAnswer==true)
        System.out.println("correct Answer");
    else
    System.out.println("wrong Answer");*/
in.close();
}
}
    
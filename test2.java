import java.util.Scanner;
public class test2 {
   
public static void main(String[] args) {
   Scanner in = new Scanner(System.in);
    System.out.println("enter words :");
    String y = in.nextLine();
    String []s = y.split(" ");
    String []c = new String[s.length];
    for (int i = (c.length-1),j=0; i >=0; i--,j++) {
        c[j]=s[i];
    }
    for (int i = 0; i < c.length; i++) {
        System.out.print(c[i]);
    }
   }
 }


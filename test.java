import java.util.Scanner;

public class test {

public static double oss(int a, int c){

int s = 1;
for (int i = 0; i < c; i++) 
   s *=a; 
return s;

}
public static double factorial(int a){
        int x = 1;
        for (int i = 1; i <= a; i++) {
            x*=i;
        }
        return x;
    }
   public static void main(String []args){
      Scanner in = new Scanner(System.in);
    System.out.println("enter num :");
    int z = in.nextInt();
    double y =0;
    for (int i = 1; i <= 10; i++) {
      y+=(oss(z, i)/factorial(i));
      
    }
   //   System.out.println(factorial(z));
   // System.out.println(oss(2,4));
   System.out.println(y);
    }
   }
 


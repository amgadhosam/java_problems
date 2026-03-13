import java.util.ArrayList;
import java.util.Scanner;
class stack{
   private int size,top;
   private char [] stackarray;
   public stack(int size){
      this.size=size;
      stackarray = new char[size];
      top = -1;
   }
   public void push(char c){
      stackarray[++top]=c;
   }
   public char pop(){
      return stackarray[top--];
   }
public char peak(){
      return stackarray[top];
   }
   public boolean isEmpty(){
      return(top==-1);
   }
   public boolean isFull(){
      return(top==size-1);
   }
}
public class main {
    public static void main(String []args){
     stack theStack =new stack(5);
      theStack.push('a');
      theStack.push('m');
      theStack.push('g');
      theStack.push('a');
      theStack.push('d');
      System.out.println();
      while (!theStack.isEmpty()) {
         System.out.print(theStack.pop());
      }
    }
}

import java.util.Scanner;
public class Vowel {
  public static void main(String args[]) {
   Scanner sc = new Scanner (System.in);
   System.out.println("Enter The string");
   String str= sc.nextLine();
   int count=0;
   for(int i=0;i<=str.length()-1;i++){
       char ch = str.charAt(i);
   if(ch == 'A' ||ch == 'E' ||ch == 'I' ||ch == 'O' ||ch == 'U' ||ch == 'a' ||ch == 'e' ||ch == 'i' ||ch == 'o' ||ch == 'u')
{
    count++;
}
}
    System.out.println("Total number of Vovels are " + count);
  }
}
import java.util.Scanner;
public class palindrome {
 public static void main(String args[]) {
   Scanner sc = new Scanner (System.in);
   System.out.println("Enter The string");
   String str= sc.nextLine();
   //1st Approach (O(n^@))
   String str2="";
   for(int i=str.length()-1;i>=0;i--){
  str2+=str.charAt(i);
   }
   if (str.equals(str2)){
    System.out.println("String is a Palindrome");
   }
   else
    System.out.println("Entered String is not a Palindrome ");

    //2nd Approach (O(n))
    int left=0;
    int right= str.length()-1;
    boolean ispalindrome = true;
    while(left < right){
        if(str.charAt(left) != str.charAt(right)){
            ispalindrome = false;
            break;
        }
        left++;
        right--;
    }
    if(ispalindrome){
        System.out.println("String is Palindrome");
    }
    else{
        System.out.println("String is not Palindrome");
    }

}

}
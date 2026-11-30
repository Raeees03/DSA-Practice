import java.util.Scanner;

public class anagrams {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The First string");
        String str = sc.nextLine();
        System.out.println("Enter The Second string");
        String str1 = sc.nextLine();
        if (str.length() != str1.length()) {
            System.out.println("Not Anagrams");
            return;
        }

        str = str.toLowerCase();
        str1 = str1.toLowerCase();
        int[] arr = new int[26];
        for (int i = 0; i < str.length(); i++) {
            arr[str.charAt(i) - 'a']++;
            arr[str1.charAt(i) - 'a']--;
        }
        for (int count : arr) {
            if (count != 0) {
                System.out.println("Not Anagrams");
                return;
            }
        }

        System.out.println("Anagrams");
    }
}

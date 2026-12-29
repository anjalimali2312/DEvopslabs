import java.util.*;

public class caesercipher{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your choice:");
        int choice = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter string:");
        String input = sc.nextLine();

        System.out.println("Enter shift key:");
        int shift = sc.nextInt();

        if(choice == 1){
        String result = encrypt(input, shift);
        System.out.println("Encrypted string:" + result);
        }

        if(choice == 2){
        String result2 = decrypt(input, shift);
        System.out.println("Encrypted string:" + result2);
        }


    }

    public static String encrypt(String text, int shift){

        String result = "";
        for(int i = 0; i < text.length(); i++){
            char ch = text.charAt(i);
            if(ch >= 'A' && ch <= 'Z'){
                ch = (char) ('A' + (ch - 'A' + shift) % 26);
            }
            else if(ch >= 'a' && ch <= 'z'){
                ch = (char) ('a' + (ch - 'a' + shift) % 26);
            }
            result += ch;
        }

        return result;
    }

    public static String decrypt(String text, int shift){
        String result = "";
        for(int i = 0; i < text.length(); i++){
            char ch = text.charAt(i);
            if(ch >= 'A' && ch <= 'Z'){
                ch = (char) ('A' + (ch - 'A' - shift + 26) % 26);
            }
            else if(ch >= 'a' && ch <= 'z'){
                ch = (char) ('a' + (ch - 'a' - shift + 26) % 26);
            }
            result += ch;
        }

        return result;
    }

}
import java.util.Arrays;
import java.util.Scanner;

public class RearrangeWords {
    public static String rearrangeWords(String s) {
        String[] arr=s.split(" ");
        Arrays.sort(arr,(a,b) ->a.length()-b.length());
        String max=arr[0];
        for(int i=1;i<arr.length;i++){
            max+=" "+arr[i];
        }
        return Character.toUpperCase(max.charAt(0))+max.substring(1).toLowerCase();
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the string:");
        String s=sc.nextLine();
        System.out.println(rearrangeWords(s)); 
    }
    
}

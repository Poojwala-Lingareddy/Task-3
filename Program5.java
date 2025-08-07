//Write a Java Program that to Check Whether Given String is Anagram or not ?
import java.util.Arrays;
class anagram{
    public static void main(String[] args) {
        String str1 = "clam";
        String str2 = "calm";
        char ch1[] = str1.toCharArray();
        char ch2[] = str2.toCharArray();
        Arrays.sort(ch1);
        Arrays.sort(ch2);
        if(Arrays.equals(ch1, ch2)){
            System.out.println("Anagram");
        }
        else{
            System.out.println("Not an Anagram");
        }
    }
}
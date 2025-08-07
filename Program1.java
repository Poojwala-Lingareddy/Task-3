//Write a Java Program that to check whether user given Character is Present in String or not ?
import java.util.Scanner;
class value2{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String st = "vijay";
        System.out.println("Enter a Character:");
        char u = sc.next().charAt(0);
        if(st.contains(String.valueOf(u))){
            System.out.println("Present");
        }
        else{
            System.out.println("Not Present");
        }
    }
}
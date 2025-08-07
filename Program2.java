//Write a Java Program that to Check Whether Given number is Buzz Number or Not ?
class buzz{
    public static void main(String[] args) {
        int num = 301;
        int digit = 7;
        String Snum = String.valueOf(num);
        String value = String.valueOf(digit);
        if(num%7==0 || Snum.contains(value)){
            System.out.println(num+" is a Buzz number");
        }
        else{
            System.out.println(num+" is not a Buzz number");
        }
    }
}
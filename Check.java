/*write a java program to check weather the given number is divded by both 3 and 5 or not*/

public class Check {
    public static void main(String[] args) {
        int a = 437;

        if (a % 3 == 0 && a % 5 == 0) {
            System.out.println("The number is divisible by both 3 and 5");
        } else {
            System.out.println("The number is not divisible by both 3 and 5");
        }
    }
}
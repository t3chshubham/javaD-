//wap to count the odd digits of a given number.

public class odddigit {
    public static void main(String[] args) {
        int num = 2376;   
        int count = 0;
        while(num > 0) {
            int digit = num % 10;   

            if(digit % 2 == 1) {   
                count++;
            }

            num = num / 10;        
        }

        System.out.println("Odd digits count = " + count);
    }
}
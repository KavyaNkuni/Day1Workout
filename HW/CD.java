public class CD {
    public static void main(String[] args) {

        int num = 12345;   // Given number
        int count = 0;

        while (num != 0) {
            num = num / 10;   // Remove last digit
            count++;
        }

        System.out.println("Number of digits: " + count);
    }
}

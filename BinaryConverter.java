import java.util.Scanner;

public class BinaryConverter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter a number between 1 and 255: ");
        int number = scanner.nextInt();
        
        // Validate input range
        if (number < 1 || number > 255) {
            System.out.println("Please enter a number between 1 and 255");
            return;
        }
        
        // Convert to binary and pad with leading zeros to make 8 digits
        String binary = Integer.toBinaryString(number);
        String paddedBinary = String.format("%8s", binary).replace(' ', '0');
        
        System.out.println("Binary representation: " + paddedBinary);
        
        scanner.close();
    }
}
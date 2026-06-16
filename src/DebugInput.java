import java.util.Scanner;
public class DebugInput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int count = 0;
        while (sc.hasNextLine() && count < 5) {
            String line = sc.nextLine();
            System.out.println("Read[" + count + "]: '" + line + "' len=" + line.length());
            for (int i = 0; i < line.length(); i++) {
                System.out.printf("  char[%d] = %d (0x%X)%n", i, (int)line.charAt(i), (int)line.charAt(i));
            }
            count++;
        }
    }
}
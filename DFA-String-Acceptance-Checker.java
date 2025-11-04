import java.util.Scanner;

public class DFA_thatendswith_01 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        while (true) {
            System.out.print("Input: ");
            String str = input.nextLine();

            if (str.equalsIgnoreCase("exit")) {
                System.out.println("Program ended.");
                break;
            }

            int state = 0;

            for (int i = 0; i < str.length(); i++) {
                char ch = str.charAt(i);

                if (state == 0) {
                    if (ch == '0')
                        state = 1;
                    else
                        state = 0;
                } else if (state == 1) {
                    if (ch == '1')
                        state = 2;
                    else
                        state = 1;
                } else if (state == 2) {
                    if (ch == '0')
                        state = 1;
                    else
                        state = 0;
                }
            }

            if (state == 2)
                System.out.println("Output: Accepted\n");
            else
                System.out.println("Output: Rejected\n");
        }

        input.close();
    }
}

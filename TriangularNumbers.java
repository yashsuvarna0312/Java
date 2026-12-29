
public class TriangularNumbers {
    public static void main(String[] args) {

        int n = 10;
        int sum = 0;

        System.out.println("Triangular Number Series:");

        for (int i = 1; i <= n; i++) {
            sum = sum + i;
            System.out.print(sum + " ");
        }
    }
}

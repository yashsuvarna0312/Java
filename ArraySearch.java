
public class ArraySearch {
    public static void main(String[] args) {

        int arr[] = {10, 20, 30, 40, 50};

        int search = 30;
        int found = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == search) {
                found = 1;
                break;
            }
        }

        if (found == 1) {
            System.out.println("Element found in array");
        } else {
            System.out.println("Element not found in array");
        }
    }
}

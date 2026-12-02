import java.util.ArrayList;
import java.util.Arrays;

public class ArrayComparison {
    public static void main(String[] args) {

        // Arrays have a fixed size.
        int[] numbers = {10, 20, 30};

        System.out.println("Array: " + Arrays.toString(numbers));

        // Array elements can be changed.
        numbers[0] = 15;

        System.out.println("Updated array: " + Arrays.toString(numbers));
        System.out.println("Array size: " + numbers.length);

        // ArrayLists can grow or shrink.
        ArrayList<Integer> list = new ArrayList<>();

        list.add(10);
        list.add(20);
        list.add(30);

        System.out.println("ArrayList: " + list);

        // ArrayLists allow elements to be added and removed.
        list.add(40);
        list.remove(0);

        System.out.println("Updated ArrayList: " + list);
        System.out.println("ArrayList size: " + list.size());
    }
}
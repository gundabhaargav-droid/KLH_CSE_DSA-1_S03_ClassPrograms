import java.util.Arrays;

public class CopyArray {
    public static void main(String[] args) {
        int[] source = {10, 20, 30, 40, 50};

        int[] destination = new int[source.length];
        
        
        for (int i = 0; i < source.length; i++) {
            destination[i] = source[i];
        }
        
        System.out.println("Original Array: " + Arrays.toString(source));
        System.out.println("Copied Array:   " + Arrays.toString(destination));
    }
}

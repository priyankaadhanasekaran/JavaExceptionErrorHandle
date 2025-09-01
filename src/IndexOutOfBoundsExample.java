public class IndexOutOfBoundsExample {
    public static void main(String[] args) {
        try {
            int[] arr = {1, 2, 3};
            System.out.println(arr[5]); // Invalid index
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Invalid array index!");
        }

        try {
            String str = "Hello";
            System.out.println(str.charAt(10)); // Invalid index
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("Error: Invalid string index!");
        }
    }
}

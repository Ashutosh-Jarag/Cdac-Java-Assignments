package day7_array;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            // Enter the size of the array
            System.out.println("Enter the size of the Array: ");
            int size = sc.nextInt();

            int[] arr = new int[size];

            // Enter elements
            for (int i = 0; i < size; i++) {
                System.out.println("Enter the array element of the index " + i + ":");
                arr[i] = sc.nextInt();
            }

            // Display
            System.out.println("****** Elements of the given array: *******");
            for (int i = 0; i < arr.length; i++) {
                System.out.println(arr[i]);
            }

            // Accept index to search
            System.out.print("Array element to search: ");
            int index = sc.nextInt();  // ✅ Fixed here

            // Display element
            System.out.println("Element present at index [" + index + "] = " + arr[index]);

        } catch (NumberFormatException e) {
            System.out.println("Number Error: Enter a valid number!");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Index Error: Index is out of bounds!");
        } catch (NegativeArraySizeException e) {
            System.out.println("Size Error: Size cannot be negative!");
        }
    }
}
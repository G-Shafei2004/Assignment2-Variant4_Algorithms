import java.util.Stack;
/*
Task 3: Next Greater Element

Idea:
Traverse the array from right to left and use a stack.
Remove all smaller or equal elements from the stack.
If stack is empty, answer is -1, otherwise top of stack is the next greater element.

Time Complexity: O(n)
Space Complexity: O(n)
*/
public class Task3NextGreaterElement {

    public static int[] nextGreaterElements(int[] arr) {
        int n = arr.length;
        int[] result = new int[n];
        Stack<Integer> stack = new Stack<>();

        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && stack.peek() <= arr[i]) {
                stack.pop();
            }

            if (stack.isEmpty()) {
                result[i] = -1;
            } else {
                result[i] = stack.peek();
            }

            stack.push(arr[i]);
        }

        return result;
    }

    public static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] arr = {4, 5, 2, 10, 8};

        System.out.print("Original array: ");
        printArray(arr);

        int[] result = nextGreaterElements(arr);

        System.out.print("Next greater elements: ");
        printArray(result);
    }
}
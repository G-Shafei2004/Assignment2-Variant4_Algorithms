import java.util.Collections;
import java.util.PriorityQueue;

/*
Task 7: Median from Data Stream

Idea:
Use two heaps:
1) Max-Heap for the smaller half
2) Min-Heap for the larger half
Balance both heaps after each insertion.
If sizes are equal, median is average of two tops.
Otherwise, median is the top of max-heap.

Time Complexity:
addNum -> O(log n)
findMedian -> O(1)

Space Complexity: O(n)
*/

public class Task7MedianFromDataStream {

    static class MedianFinder {
        private PriorityQueue<Integer> smallHalf; // max-heap
        private PriorityQueue<Integer> largeHalf; // min-heap

        public MedianFinder() {
            smallHalf = new PriorityQueue<>(Collections.reverseOrder());
            largeHalf = new PriorityQueue<>();
        }

        public void addNum(int num) {
            if (smallHalf.isEmpty() || num <= smallHalf.peek()) {
                smallHalf.offer(num);
            } else {
                largeHalf.offer(num);
            }

            if (smallHalf.size() > largeHalf.size() + 1) {
                largeHalf.offer(smallHalf.poll());
            } else if (largeHalf.size() > smallHalf.size()) {
                smallHalf.offer(largeHalf.poll());
            }
        }

        public double findMedian() {
            if (smallHalf.size() == largeHalf.size()) {
                return (smallHalf.peek() + largeHalf.peek()) / 2.0;
            } else {
                return smallHalf.peek();
            }
        }
    }

    public static void main(String[] args) {
        MedianFinder mf = new MedianFinder();

        mf.addNum(1);
        System.out.println("Median after adding 1: " + mf.findMedian());

        mf.addNum(2);
        System.out.println("Median after adding 2: " + mf.findMedian());

        mf.addNum(3);
        System.out.println("Median after adding 3: " + mf.findMedian());

        mf.addNum(4);
        System.out.println("Median after adding 4: " + mf.findMedian());
    }
}
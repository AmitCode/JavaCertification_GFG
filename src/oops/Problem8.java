package oops;

import java.util.PriorityQueue;

public class Problem8 {
}

class priorityQueue
{
    /**
     * This main function demonstrates the usage of PriorityQueue. It creates a
     * PriorityQueue of Integer objects and adds a series of integers to it.
     * Then it removes the elements from the queue in the order of their
     * priority and prints them to the console.
     *
     * @param args The command line arguments are not used.
     */
    public static void main(String args[])
    {
        PriorityQueue<Integer> queue =
                new PriorityQueue<>();
        queue.add(11);
        queue.add(10);
        queue.add(22);
        queue.add(5);
        queue.add(12);
        queue.add(2);

        while (queue.isEmpty() == false)
            System.out.printf("%d ", queue.remove());

        System.out.println();
    }
}

//Explanation
//Priority queue always outputs the minimum element from the queue when
// remove() method is called, no matter what the sequence of input is.
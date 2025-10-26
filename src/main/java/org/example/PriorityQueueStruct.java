package org.example;

import java.util.PriorityQueue;
import java.util.Scanner;
public class PriorityQueueStruct {
    PriorityQueueStruct(PriorityQueue<String> priorityQueue, Scanner scanner){

        while(priorityQueue.offer("")){

            priorityQueue.remove("");

            try {
                priorityQueue.add(A_format.decimalFormat().format(scanner.nextInt()));//Integer.parseInt(scanner.next())));

                System.out.println(priorityQueue.isEmpty());

                System.out.println(priorityQueue.size());

                System.out.println(priorityQueue);

            } catch (Exception e) {

                throw new RuntimeException(e);
            }

        }
    }
}

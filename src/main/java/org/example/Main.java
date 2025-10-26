/*

This program is filling a priority queue with numbers
prints its size and its elements

 */
package org.example;

import java.text.*;

import java.util.PriorityQueue;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws ParseException {

        Scanner scanner =  Scan.scanner;

        System.out.print("Enter a number:");

        while (scanner.hasNextInt()){

            PriorityQueue<String> priorityQueue = new PriorityQueue<>();

            new PriorityQueueStruct(priorityQueue,scanner);

        }
    }
}
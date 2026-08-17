/*
Mariane Alidio
w19740405
*/

package algorithm.coursework;

import java.util.*;
import java.io.*;

public class Main {

    public static void main(String[] args) {
        try {
            Scanner scanner = new Scanner(new File("input.txt"));

            int n = scanner.nextInt();

            Graph graph = new Graph();

            graph.addEdgesFromFile(scanner);

            scanner.close();

            MaxFlowCalculator solver = new MaxFlowCalculator(graph);
            int maxFlow = solver.maxFlow(0, n - 1);

            System.out.println("Maximum Flow: " + maxFlow);

        } catch (FileNotFoundException e) {
            System.out.println("Input file not found.");
            e.printStackTrace();
        }
    }
}

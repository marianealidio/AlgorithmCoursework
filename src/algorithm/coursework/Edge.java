/*
Mariane Alidio
w19740405
 */
package algorithm.coursework;


public class Edge {

    public int source;
    public int target;
    public int capacity;
    public int flow;

    public Edge(int source, int target, int capacity) {
        this.source = source;
        this.target = target;
        this.capacity = capacity;
        this.flow = 0;
    }

    public int remainingCapacity() {
        return capacity - flow;
    }

    public void addFlow(int additionalFlow) {
        flow += additionalFlow;
    }
}

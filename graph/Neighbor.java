package graph;

public class Neighbor implements Comparable<Neighbor> {

    private final Vertex vertex;
    private final int cost;
    private final int totalCost;

    public Neighbor(Vertex vertex, int cost) {
        this.vertex = vertex;
        this.cost = cost;
        this.totalCost = vertex.getDistanceToSource() + cost;
    }

    public int getCost() {
        return cost;
    }

    public Vertex getVertex() {
        return vertex;
    }

    public int getTotalCost() {
        return totalCost;
    }

    @Override
    public int compareTo(Neighbor otherNeighbor) {
        return Integer.compare(this.totalCost, otherNeighbor.totalCost);
    }

    public boolean equals(Neighbor otherNeighbor) {
        return this.totalCost == otherNeighbor.totalCost && this.vertex.getName().equals(otherNeighbor.getVertex().getName());
    }
}

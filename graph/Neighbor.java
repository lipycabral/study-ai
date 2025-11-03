package graph;

public class Neighbor {

    private final Vertex vertex;
    private final int cost;

    public Neighbor(Vertex vertex, int cost) {
        this.vertex = vertex;
        this.cost = cost;
    }

    public int getCost() {
        return cost;
    }

    public Vertex getVertex() {
        return vertex;
    }
}

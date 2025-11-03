package graph;

import java.util.ArrayList;
import java.util.List;

public class Vertex implements Comparable<Vertex> {

    private String name = "";
    private boolean visited = false;
    private int distanceToSource = 0;
    private final List<Neighbor> neighbors = new ArrayList<>();

    public Vertex(String name, int distanceToSource) {
        this.name = name;
        this.distanceToSource = distanceToSource;
    }

    public int getSizeNeighbors() {
        return neighbors.size();
    }


    public List<Neighbor> getNeighbors() {
        return neighbors;
    }

    public int getDistanceToSource() {
        return distanceToSource;
    }

    public String getName() {
        return name;
    }

    public boolean getVisited() {
        return visited;
    }

    public void setVisited(boolean value) {
        visited = value;
    }

    public void addNeighbor(Vertex vertex, int cost) {
        int i = 0;
        while (i < neighbors.size() && neighbors.get(i).getVertex().compareTo(vertex) < 0) {
            i++;
        }
        neighbors.add(i, new Neighbor(vertex, cost));
    }

    @Override
    public int compareTo(Vertex otherVertex) {
        return Integer.compare(distanceToSource, otherVertex.distanceToSource);
    }

    public boolean equals(Vertex otherVertex) {
        return this.distanceToSource == otherVertex.distanceToSource && this.name.equals(otherVertex.name);
    }

    public void removeNeighbor(Vertex vertex) {
        for (Neighbor neighbor : neighbors) {
            if (neighbor.getVertex().getName().equals(vertex.getName())) {
                neighbors.remove(neighbor);
                break;
            }
        }
    }

    public void showNeighbors() {
        for (Neighbor neighbor : neighbors) {
            System.out.println(neighbor.getVertex().getName() + " - " + neighbor.getVertex().getDistanceToSource());
        }
    }

    public Vertex findClosestByStraightLine() {
        Vertex closestVertex = neighbors.get(0).getVertex();
        System.out.println("----------------------");
        System.out.println("Atual: " + name);
        System.out.println("----------------------");
        showNeighbors();
        System.out.println("----------------------");
        System.out.println("Escolhido: " + closestVertex.name);
        System.out.println("----------------------");
        System.out.println();
        System.out.println();
        System.out.println();
        if (closestVertex.distanceToSource > 0) {
            return closestVertex.findClosestByStraightLine();
        } else if (closestVertex.distanceToSource == 0) {
            System.out.println("You have arrived in " + closestVertex.getName());
        }
        return null;
    }
}

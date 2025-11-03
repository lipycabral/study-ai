package algorithm;

import graph.Neighbor;
import graph.Vertex;
import vector.OrderedVector;

public class GreedySearch {

    private final Vertex objetive;
    private boolean found = false;

    public GreedySearch (Vertex objective) {
        this.objetive = objective;
    }

    public void search(Vertex actual) {
        System.out.println("------------");
        System.out.println("Atual: " + actual.getName());
        
        if (actual.equals(objetive)) {
            found = true;
            System.out.println("Encontrado: " + found);
        } else {
            OrderedVector orderedVector = new OrderedVector(actual.getSizeNeighbors());
            for (Neighbor neighbor : actual.getNeighbors()) {
                neighbor.getVertex().setVisited(true);
                orderedVector.insert(neighbor.getVertex());
            }
            orderedVector.print();
            if (orderedVector.getData()[0] != null) {
                search(orderedVector.getData()[0]);
            }
        }
    }
}

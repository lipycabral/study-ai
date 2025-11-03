package algorithm;

import graph.Neighbor;
import graph.Vertex;
import vector.GreedyOrderedVector;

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
            GreedyOrderedVector GreedyOrderedVector = new GreedyOrderedVector(actual.getSizeNeighbors());
            for (Neighbor neighbor : actual.getNeighbors()) {
                neighbor.getVertex().setVisited(true);
                GreedyOrderedVector.insert(neighbor.getVertex());
            }
            GreedyOrderedVector.print();
            if (GreedyOrderedVector.getData()[0] != null) {
                search(GreedyOrderedVector.getData()[0]);
            }
        }
    }
}

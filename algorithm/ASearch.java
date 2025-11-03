package algorithm;

import graph.Neighbor;
import graph.Vertex;
import vector.AOrderedVector;

public class ASearch {

    private final Vertex objetive;
    private boolean found = false;

    public ASearch(Vertex objective) {
        this.objetive = objective;
    }

    public void search(Vertex actual) {
        System.out.println("------------");
        System.out.println("Atual: " + actual.getName());

        if (actual.equals(objetive)) {
            found = true;
            System.out.println("Encontrado: " + found);
        } else {
            AOrderedVector aOrderedVector = new AOrderedVector(actual.getSizeNeighbors());
            for (Neighbor neighbor : actual.getNeighbors()) {
                if (!neighbor.getVertex().getVisited()) {
                    neighbor.getVertex().setVisited(true);
                    aOrderedVector.insert(neighbor);
                }
            }
            aOrderedVector.print();
            if (aOrderedVector.getData()[0] != null) {
                search(aOrderedVector.getData()[0].getVertex());
            }
        }
    }
}

package graph;

import algorithm.ASearch;
import vector.GreedyOrderedVector;

public class Graph {

    public static void main(String[] args) {
        Vertex arad = new Vertex("Arad", 366);
        Vertex zerind = new Vertex("Zerind", 374);
        Vertex oradea = new Vertex("Oradea", 380);
        Vertex sibiu = new Vertex("Sibiu", 253);
        Vertex timisoara = new Vertex("Timisoara", 329);
        Vertex lugoj = new Vertex("Lugoj", 244);
        Vertex mehadia = new Vertex("Mehadia", 244);
        Vertex dobreta = new Vertex("Dobreta", 241);
        Vertex craiova = new Vertex("Craiova", 160);
        Vertex rimnicu = new Vertex("Rimnicu", 193);
        Vertex fagaras = new Vertex("Fagaras", 176);
        Vertex pitesti = new Vertex("Pitesti", 100);
        Vertex bucharest = new Vertex("Bucharest", 0);
        Vertex giurgiu = new Vertex("Giurgiu", 77);

        arad.addNeighbor(zerind, 75);
        arad.addNeighbor(sibiu, 140);
        arad.addNeighbor(timisoara, 118);

        zerind.addNeighbor(arad, 75);
        zerind.addNeighbor(oradea, 71);

        oradea.addNeighbor(zerind, 71);
        oradea.addNeighbor(sibiu, 151);

        sibiu.addNeighbor(arad, 140);
        sibiu.addNeighbor(oradea, 151);
        sibiu.addNeighbor(fagaras, 99);
        sibiu.addNeighbor(rimnicu, 80);

        timisoara.addNeighbor(arad, 118);
        timisoara.addNeighbor(lugoj, 111);

        lugoj.addNeighbor(timisoara, 111);
        lugoj.addNeighbor(mehadia, 70);

        mehadia.addNeighbor(lugoj, 70);
        mehadia.addNeighbor(dobreta, 75);

        dobreta.addNeighbor(mehadia, 75);
        dobreta.addNeighbor(craiova, 120);

        craiova.addNeighbor(dobreta, 120);
        craiova.addNeighbor(rimnicu, 146);
        craiova.addNeighbor(pitesti, 138);

        rimnicu.addNeighbor(sibiu, 80);
        rimnicu.addNeighbor(craiova, 146);
        rimnicu.addNeighbor(pitesti, 97);

        fagaras.addNeighbor(sibiu, 99);
        fagaras.addNeighbor(bucharest, 211);

        pitesti.addNeighbor(craiova, 138);
        pitesti.addNeighbor(rimnicu, 97);
        pitesti.addNeighbor(bucharest, 101);

        bucharest.addNeighbor(fagaras, 211);
        bucharest.addNeighbor(pitesti, 101);
        bucharest.addNeighbor(giurgiu, 90);

        GreedyOrderedVector GreedyOrderedVector = new GreedyOrderedVector(5);
        GreedyOrderedVector.insert(arad);
        GreedyOrderedVector.insert(craiova);
        GreedyOrderedVector.insert(bucharest);
        GreedyOrderedVector.insert(dobreta);

        GreedyOrderedVector.print();

        // GreedySearch greedySearch = new GreedySearch(bucharest);
        // greedySearch.search(arad);

        ASearch aSearch = new ASearch(bucharest);
        aSearch.search(arad);

        // arad.findClosestByStraightLine();

    }
}

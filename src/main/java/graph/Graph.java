package graph;

import java.util.*;

public class Graph {
    private final List<String> nodes;
    private final List<Edge> edges;
    private final Map<String,Integer> idx;

    public Graph(List<String> nodes, List<Edge> edges) {
        this.nodes = List.copyOf(nodes);
        this.edges = List.copyOf(edges);
        this.idx = new HashMap<>();
        for (int i = 0; i < nodes.size(); i++) idx.put(nodes.get(i), i);
    }
    public int n() {
        return nodes.size();
    }
    public int m() {
        return edges.size();
    }
    public List<Edge> edges() {
        return edges;
    }
    public int indexOf(String v) {
        return idx.get(v);
    }
}

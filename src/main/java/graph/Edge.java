package graph;

public record Edge(String from, String to, double weight) implements Comparable<Edge> {
    @Override
    public int compareTo(Edge o) {
        return Double.compare(this.weight, o.weight);
    }
}

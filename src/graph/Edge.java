package graph;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Edge {
    private String from;
    private String to;
    private int weight;
    
    public Edge() {}
    
    public Edge(String from, String to, int weight) {
        this.from = from;
        this.to = to;
        this.weight = weight;
    }
    
    @JsonProperty("from")
    public String getFrom() { return from; }
    public void setFrom(String from) { this.from = from; }
    
    @JsonProperty("to")
    public String getTo() { return to; }
    public void setTo(String to) { this.to = to; }
    
    @JsonProperty("weight")
    public int getWeight() { return weight; }
    public void setWeight(int weight) { this.weight = weight; }
    
    @Override
    public String toString() {
        return String.format("%s-%s: %d", from, to, weight);
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Edge edge = (Edge) obj;
        return weight == edge.weight &&
               ((from.equals(edge.from) && to.equals(edge.to)) ||
                (from.equals(edge.to) && to.equals(edge.from)));
    }
    
    @Override
    public int hashCode() {
        return from.hashCode() + to.hashCode() + weight;
    }
}
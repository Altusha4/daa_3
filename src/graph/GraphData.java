package graph;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public class GraphData {
    private List<Graph> graphs;
    
    public GraphData() {}
    
    public GraphData(List<Graph> graphs) {
        this.graphs = graphs;
    }
    
    @JsonProperty("graphs")
    public List<Graph> getGraphs() { return graphs; }
    public void setGraphs(List<Graph> graphs) { this.graphs = graphs; }
    
    public boolean isEmpty() {
        return graphs == null || graphs.isEmpty();
    }
    
    public int getGraphCount() {
        return graphs != null ? graphs.size() : 0;
    }
}
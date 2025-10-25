package graph;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public class PrimResult {
    private int graphId;
    private List<Edge> mstEdges;
    private int totalCost;
    private int verticesCount;
    private int edgesCount;
    private int operationsCount;
    private long executionTime;
    
    public PrimResult() {}
    
    public PrimResult(int graphId, List<Edge> mstEdges, int totalCost, int verticesCount, 
                     int edgesCount, int operationsCount, long executionTime) {
        this.graphId = graphId;
        this.mstEdges = mstEdges;
        this.totalCost = totalCost;
        this.verticesCount = verticesCount;
        this.edgesCount = edgesCount;
        this.operationsCount = operationsCount;
        this.executionTime = executionTime;
    }
    
    @JsonProperty("graph_id")
    public int getGraphId() { return graphId; }
    public void setGraphId(int graphId) { this.graphId = graphId; }
    
    @JsonProperty("mst_edges")
    public List<Edge> getMstEdges() { return mstEdges; }
    public void setMstEdges(List<Edge> mstEdges) { this.mstEdges = mstEdges; }
    
    @JsonProperty("total_cost")
    public int getTotalCost() { return totalCost; }
    public void setTotalCost(int totalCost) { this.totalCost = totalCost; }
    
    @JsonProperty("vertices_count")
    public int getVerticesCount() { return verticesCount; }
    public void setVerticesCount(int verticesCount) { this.verticesCount = verticesCount; }
    
    @JsonProperty("edges_count")
    public int getEdgesCount() { return edgesCount; }
    public void setEdgesCount(int edgesCount) { this.edgesCount = edgesCount; }
    
    @JsonProperty("operations_count")
    public int getOperationsCount() { return operationsCount; }
    public void setOperationsCount(int operationsCount) { this.operationsCount = operationsCount; }
    
    @JsonProperty("execution_time_ms")
    public long getExecutionTime() { return executionTime; }
    public void setExecutionTime(long executionTime) { this.executionTime = executionTime; }
}
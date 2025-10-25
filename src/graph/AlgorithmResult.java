package graph;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public class AlgorithmResult {
    private List<Edge> mstEdges;
    private double totalCost;          // было int
    private long operationsCount;      // лучше long
    private double executionTimeMs;

    public AlgorithmResult() {}

    public AlgorithmResult(List<Edge> mstEdges, double totalCost, long operationsCount, double executionTimeMs) {
        this.mstEdges = mstEdges;
        this.totalCost = totalCost;
        this.operationsCount = operationsCount;
        this.executionTimeMs = executionTimeMs;
    }

    @JsonProperty("mst_edges")
    public List<Edge> getMstEdges() { return mstEdges; }
    public void setMstEdges(List<Edge> mstEdges) { this.mstEdges = mstEdges; }

    @JsonProperty("total_cost")
    public double getTotalCost() { return totalCost; }
    public void setTotalCost(double totalCost) { this.totalCost = totalCost; }

    @JsonProperty("operations_count")
    public long getOperationsCount() { return operationsCount; }
    public void setOperationsCount(long operationsCount) { this.operationsCount = operationsCount; }

    @JsonProperty("execution_time_ms")
    public double getExecutionTimeMs() { return executionTimeMs; }
    public void setExecutionTimeMs(double executionTimeMs) { this.executionTimeMs = executionTimeMs; }
}

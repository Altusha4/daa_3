package graph;

import com.fasterxml.jackson.annotation.JsonProperty;

public class FinalResult {
    private int graphId;
    private InputStats inputStats;
    private AlgorithmResult prim;
    private AlgorithmResult kruskal;

    public FinalResult() {}

    public FinalResult(int graphId, InputStats inputStats, AlgorithmResult prim) {
        this.graphId = graphId;
        this.inputStats = inputStats;
        this.prim = prim;
    }

    @JsonProperty("graph_id")
    public int getGraphId() { return graphId; }
    public void setGraphId(int graphId) { this.graphId = graphId; }

    @JsonProperty("input_stats")
    public InputStats getInputStats() { return inputStats; }
    public void setInputStats(InputStats inputStats) { this.inputStats = inputStats; }

    @JsonProperty("prim")
    public AlgorithmResult getPrim() { return prim; }
    public void setPrim(AlgorithmResult prim) { this.prim = prim; }

    @JsonProperty("kruskal")
    public AlgorithmResult getKruskal() { return kruskal; }
    public void setKruskal(AlgorithmResult kruskal) { this.kruskal = kruskal; }
}

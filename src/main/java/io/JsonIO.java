package io;
import com.google.gson.*;
import graph.Edge;
import graph.Graph;
import java.io.*;
import java.nio.file.*;
import java.util.*;

public class JsonIO {
    static final Gson G = new GsonBuilder().setPrettyPrinting().create();

    public static List<InputItem> loadGraphs(String path) throws IOException {
        try (Reader r = Files.newBufferedReader(Path.of(path))) {
            RootIn root = G.fromJson(r, RootIn.class);
            List<InputItem> list = new ArrayList<>();
            for (GraphIn gi : root.graphs) {
                List<Edge> es = new ArrayList<>();
                for (EdgeIn e : gi.edges) es.add(new Edge(e.from, e.to, e.weight));
                list.add(new InputItem(gi.id, new Graph(gi.nodes, es)));
            }
            return list;
        }
    }

    public static void writeKruskal(String path, List<ResultItem> items) throws IOException {
        try (Writer w = Files.newBufferedWriter(Path.of(path))) {
            Map<String,Object> root = Map.of("results", items);
            G.toJson(root, w);
        }
    }

    public static Map<String,Object> edgeMap(Edge e) {
        Map<String,Object> m = new LinkedHashMap<>();
        m.put("from", e.from()); m.put("to", e.to()); m.put("weight", e.weight());
        return m;
    }

    public record InputItem(int id, Graph graph) {}
    static class RootIn { List<GraphIn> graphs; }
    static class GraphIn { int id; List<String> nodes; List<EdgeIn> edges; }
    static class EdgeIn { String from; String to; double weight; }

    public static class AlgoBlock {
        public List<Map<String,Object>> mst_edges;
        public double total_cost;
        public long operations_count;
        public double execution_time_ms;
    }
    public static class ResultItem {
        public int graph_id;
        public Map<String,Integer> input_stats;
        public AlgoBlock kruskal;
    }
}

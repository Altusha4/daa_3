package runner;

import graph.Edge;
import io.JsonIO;
import kruskal.KruskalMST;

import java.util.*;

public class KruskalRunner {
    public static void main(String[] args) throws Exception {
        String in = args.length>0 ? args[0] : "data/input_example.json";
        String out = args.length>1 ? args[1] : "out/kruskal_output.json";

        var inputs = JsonIO.loadGraphs(in);
        List<JsonIO.ResultItem> items = new ArrayList<>();

        for (var g : inputs) {
            var r = KruskalMST.run(g.graph());
            if (r.mst.size() != g.graph().n()-1)
                throw new IllegalStateException("Graph not connected: id="+g.id());

            JsonIO.AlgoBlock kb = new JsonIO.AlgoBlock();
            kb.mst_edges = new ArrayList<>();
            for (Edge e : r.mst) kb.mst_edges.add(JsonIO.edgeMap(e));
            kb.total_cost = r.cost;
            kb.operations_count = r.ops;
            kb.execution_time_ms = r.timeMs;

            JsonIO.ResultItem item = new JsonIO.ResultItem();
            item.graph_id = g.id();
            item.input_stats = Map.of("vertices", g.graph().n(), "edges", g.graph().m());
            item.kruskal = kb;
            items.add(item);
        }

        JsonIO.writeKruskal(out, items);
        System.out.println("Saved: " + out);
    }
}

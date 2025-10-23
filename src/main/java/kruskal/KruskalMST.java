package kruskal;

import graph.Edge;
import graph.Graph;
import util.OpCounter;
import util.Timer;
import util.UnionFind;

import java.util.*;

public class KruskalMST {
    public static class Result {
        public final List<Edge> mst;
        public final double cost;
        public final long ops;
        public final double timeMs;
        public Result(List<Edge> mst, double cost, long ops, double timeMs) {
            this.mst=mst; this.cost=cost; this.ops=ops; this.timeMs=timeMs;
        }
    }

    public static Result run(Graph g) {
        List<Edge> es = new ArrayList<>(g.edges());
        OpCounter c = new OpCounter();
        es.sort((a,b) -> { c.comparisons++; return a.compareTo(b); });

        util.Timer tm = new util.Timer();
        UnionFind uf = new UnionFind(g.n());
        List<Edge> mst = new ArrayList<>();
        double cost = 0;

        for (Edge e : es) {
            int u = g.indexOf(e.from()), v = g.indexOf(e.to());
            if (uf.union(u,v)) {
                mst.add(e); cost += e.weight();
                if (mst.size()==g.n()-1) break;
            }
        }
        c.finds = uf.finds; c.unions = uf.unions;
        double timeMs = tm.stopMs();

        return new Result(mst, cost, c.comparisons + c.finds + c.unions, timeMs);
    }
}

package prim;

import graph.Edge;
import graph.Graph;
import graph.AlgorithmResult;
import java.util.*;

public class PrimMST {
    private int operationsCount;
    
    public PrimMST() {
        this.operationsCount = 0;
    }
    
    public AlgorithmResult findMST(Graph graph) {
        long startTime = System.nanoTime();  // Timer start
        operationsCount = 0;
        
        List<String> vertices = graph.getNodes();
        List<Edge> edges = graph.getEdges();
        
        // Build adjacency list
        Map<String, List<Edge>> adjacencyList = buildAdjacencyList(edges);
        
        List<Edge> mstEdges = new ArrayList<>();
        double totalCost = 0;  // Исправил на double
        Set<String> visited = new HashSet<>();
        PriorityQueue<Edge> minHeap = new PriorityQueue<>(
            Comparator.comparingInt(Edge::getWeight) // вместо comparingDouble
);
        
        // Start with first vertex
        if (!vertices.isEmpty()) {
            String startVertex = vertices.get(0);
            visited.add(startVertex);
            operationsCount++;
            
            // Add all edges from start vertex to heap
            for (Edge edge : adjacencyList.getOrDefault(startVertex, new ArrayList<>())) {
                minHeap.offer(edge);
                operationsCount++;
            }
        }
        
        // Main algorithm loop
        while (!minHeap.isEmpty() && visited.size() < vertices.size()) {
            Edge currentEdge = minHeap.poll();
            operationsCount++;
            
            String nextVertex = getUnvisitedVertex(currentEdge, visited);
            
            if (nextVertex != null) {
                visited.add(nextVertex);
                operationsCount++;
                
                mstEdges.add(currentEdge);
                totalCost += currentEdge.getWeight();
                operationsCount += 2;
                
                // Add all edges from the new vertex to heap
                for (Edge edge : adjacencyList.getOrDefault(nextVertex, new ArrayList<>())) {
                    if (hasUnvisitedVertex(edge, visited)) {
                        minHeap.offer(edge);
                        operationsCount++;
                    }
                }
            }
        }
        
        long endTime = System.nanoTime();  // Timer end
        double executionTimeMs = (endTime - startTime) / 1_000_000.0;  // Timer calculation
        
        return new AlgorithmResult(mstEdges, totalCost, operationsCount, executionTimeMs);
    }
    
    private String getUnvisitedVertex(Edge edge, Set<String> visited) {
        if (visited.contains(edge.getFrom()) && !visited.contains(edge.getTo())) {
            return edge.getTo();
        } else if (visited.contains(edge.getTo()) && !visited.contains(edge.getFrom())) {
            return edge.getFrom();
        }
        return null;
    }
    
    private boolean hasUnvisitedVertex(Edge edge, Set<String> visited) {
        return !visited.contains(edge.getFrom()) || !visited.contains(edge.getTo());
    }
    
    private Map<String, List<Edge>> buildAdjacencyList(List<Edge> edges) {
        Map<String, List<Edge>> adjacencyList = new HashMap<>();
        
        for (Edge edge : edges) {
            adjacencyList
                .computeIfAbsent(edge.getFrom(), _ -> new ArrayList<>())
                .add(edge);
            adjacencyList
                .computeIfAbsent(edge.getTo(), _ -> new ArrayList<>())
                .add(edge);
            operationsCount += 2;
        }
        
        return adjacencyList;
    }
}
package runner;

import graph.*;
import prim.PrimMST;
import io.JsonIO;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class MainRunner {
    
    public static void main(String[] args) {
        if (args.length < 1) {
            System.out.println("Usage: java runner.MainRunner <input_file.json>");
            System.out.println("Example: java runner.MainRunner input_example.json");
            return;
        }
        
        try {
            String inputFile = args[0];
            
            // Read input data
            System.out.println("Reading graph data from: " + inputFile);
            GraphData graphData = JsonIO.readGraphDataFromFile(inputFile);
            
            if (graphData.isEmpty()) {
                System.out.println("No graphs found in the input file!");
                return;
            }
            
            System.out.println("Found " + graphData.getGraphCount() + " graph(s) to process\n");
            
            // Process each graph
            List<FinalResult> allResults = new ArrayList<>();
            PrimMST prim = new PrimMST();
            
            for (Graph graph : graphData.getGraphs()) {
                System.out.println("Processing Graph ID: " + graph.getId());
                JsonIO.printGraphInfo(graph);
                
                // Run Prim's algorithm
                AlgorithmResult primResult = prim.findMST(graph);
                
                // Create input stats
                InputStats inputStats = new InputStats(graph.getVertexCount(), graph.getEdgeCount());
                
                // Create final result
                FinalResult finalResult = new FinalResult(graph.getId(), inputStats, primResult);
                allResults.add(finalResult);
                
                // Print results for this graph
                printSingleResult(finalResult);
                System.out.println();
            }
            
            // Save all results to file
            String outputFile = "prim_output.json";
            JsonIO.saveResultsToFile(allResults, outputFile);
            System.out.println("All results saved to: " + outputFile);
            
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("Unexpected error: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private static void printSingleResult(FinalResult result) {
        AlgorithmResult prim = result.getPrim();
        
        System.out.println("=== PRIM'S ALGORITHM RESULTS ===");
        System.out.println("Graph ID: " + result.getGraphId());
        System.out.println("Input - Vertices: " + result.getInputStats().getVertices() + 
                          ", Edges: " + result.getInputStats().getEdges());
        System.out.println("Total MST Cost: " + prim.getTotalCost());
        System.out.println("Operations Performed: " + prim.getOperationsCount());
        System.out.println("Execution Time: " + String.format("%.2f", prim.getExecutionTimeMs()) + " ms");
        System.out.println("MST Edges (" + prim.getMstEdges().size() + "):");
        
        for (int i = 0; i < prim.getMstEdges().size(); i++) {
            Edge edge = prim.getMstEdges().get(i);
            System.out.printf("  %2d. %s-%s (cost: %d)\n", 
                i + 1, edge.getFrom(), edge.getTo(), edge.getWeight());
        }
    }
}
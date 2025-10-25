package io;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import graph.Graph;
import graph.GraphData;
import graph.FinalResult;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.io.File;
import java.io.IOException;
import java.util.List;

public class JsonIO {
    private static final ObjectMapper mapper = new ObjectMapper();
    
    static {
        mapper.enable(SerializationFeature.INDENT_OUTPUT);
    }
    
    public static GraphData readGraphDataFromFile(String filename) throws IOException {
        String content = new String(Files.readAllBytes(Paths.get(filename)));
        return mapper.readValue(content, GraphData.class);
    }
    
    public static void saveResultsToFile(List<FinalResult> results, String filename) throws IOException {
        // Create wrapper for results
        ResultsWrapper wrapper = new ResultsWrapper(results);
        mapper.writeValue(new File(filename), wrapper);
    }
    
    // Wrapper class for the final JSON structure
    @SuppressWarnings("unused")
    private static class ResultsWrapper {
        @com.fasterxml.jackson.annotation.JsonProperty("results")
        private java.util.List<graph.FinalResult> results;
        
        public ResultsWrapper() {}
        public ResultsWrapper(java.util.List<graph.FinalResult> results) { 
            this.results = results; 
        } public java.util.List<graph.FinalResult> getResults() { 
            return results;
        } 
}

    
    public static void printGraphInfo(Graph graph) {
        System.out.println("Graph ID: " + graph.getId());
        System.out.println("Vertices: " + graph.getVertexCount() + " - " + String.join(", ", graph.getNodes()));
        System.out.println("Edges: " + graph.getEdgeCount());
    }
}
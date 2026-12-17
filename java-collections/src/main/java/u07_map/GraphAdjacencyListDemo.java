package u07_map;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Graph as an adjacency list: each node is a KEY,
 * and its VALUE is the list of nodes it is connected to.
 *
 *   A --- B
 *   |     |
 *   C --- D --- E
 *
 * This graph is undirected: an edge A-B means A knows B and B knows A.
 *
 * - addEdge: O(1) amortized on average (the ArrayList sometimes resizes)
 * - neighbors: O(1) on average
 * - hasEdge: O(d), where d is the number of neighbors of that node
 * - Space: O(V + E), where V is nodes and E is edges
 *
 * Note: neighbors are stored in a List, so calling addEdge("A", "B") twice
 * stores the edge twice. Use a Set<String> instead of a List to prevent that.
 */
public class GraphAdjacencyListDemo {

    // LinkedHashMap keeps insertion order, so the output is easy to follow
    static Map<String, List<String>> graph = new LinkedHashMap<>();

    static void addEdge(String a, String b) {
        // computeIfAbsent: create an empty list the first time we see a node
        graph.computeIfAbsent(a, k -> new ArrayList<>()).add(b);
        graph.computeIfAbsent(b, k -> new ArrayList<>()).add(a);
    }

    public static void main(String[] args) {
        addEdge("A", "B");
        addEdge("A", "C");
        addEdge("B", "D");
        addEdge("C", "D");
        addEdge("D", "E");

        // Print the whole graph
        for (Map.Entry<String, List<String>> entry : graph.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
        // A -> [B, C]
        // B -> [A, D]
        // C -> [A, D]
        // D -> [B, C, E]
        // E -> [D]

        System.out.println("Neighbors of D:   " + graph.get("D"));                      // [B, C, E]
        System.out.println("Degree of D:      " + graph.get("D").size());              // 3
        System.out.println("Edge A-B exists:  " + graph.get("A").contains("B"));       // true
        System.out.println("Edge A-E exists:  " + graph.get("A").contains("E"));       // false
        System.out.println("Neighbors of Z:   " + graph.getOrDefault("Z", List.of())); // []: no such node
    }
}

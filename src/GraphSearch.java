import java.util.*;

public class GraphSearch {
    private final Map<Character, List<Character>> adj = new LinkedHashMap<>();

    public void addAdjList(char v, char... neighbors) {
        List<Character> list = new ArrayList<>();
        for (char n : neighbors) list.add(n);
        adj.put(v, list);
    }

    // Recursive DFS (Sedgewick & Wayne, Algorithms 4e, p.537)
    public void dfs(char source) {
        Set<Character> marked = new HashSet<>();
        List<Character> order = new ArrayList<>();
        System.out.println("---- DFS trace from " + source + " ----");
        dfsHelper(source, marked, order, 0);
        System.out.println("DFS visit order: " + order);
    }

    private void dfsHelper(char v, Set<Character> marked, List<Character> order, int depth) {
        marked.add(v);
        order.add(v);
        System.out.println("  ".repeat(depth) + "visit " + v);
        for (char w : adj.get(v)) {
            if (!marked.contains(w)) dfsHelper(w, marked, order, depth + 1);
        }
    }

    // Iterative BFS (Sedgewick & Wayne, p.539)
    public void bfs(char source) {
        Set<Character> marked = new HashSet<>();
        List<Character> order = new ArrayList<>();
        Queue<Character> queue = new ArrayDeque<>();
        System.out.println("---- BFS trace from " + source + " ----");
        marked.add(source);
        queue.offer(source);
        while (!queue.isEmpty()) {
            char v = queue.poll();
            order.add(v);
            System.out.print("dequeue " + v + " | enqueue:");
            for (char w : adj.get(v)) {
                if (!marked.contains(w)) {
                    marked.add(w);
                    queue.offer(w);
                    System.out.print(" " + w);
                }
            }
            System.out.println(" | queue=" + queue);
        }
        System.out.println("BFS visit order: " + order);
    }

    public static void main(String[] args) {
        GraphSearch g = new GraphSearch();
        g.addAdjList('A', 'C', 'B', 'D');
        g.addAdjList('B', 'A', 'C', 'E', 'G');
        g.addAdjList('C', 'A', 'B', 'D');
        g.addAdjList('D', 'C', 'A');
        g.addAdjList('E', 'G', 'F', 'B');
        g.addAdjList('F', 'G', 'E');
        g.addAdjList('G', 'F', 'B');

        g.dfs('A');
        System.out.println();
        g.bfs('A');
    }
}
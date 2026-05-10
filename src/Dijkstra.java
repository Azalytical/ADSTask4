import java.util.*;

public class Dijkstra {
    static class Edge {
        String to;
        int weight;
        Edge(String to, int w) { this.to = to; this.weight = w; }
    }

    private final Map<String, List<Edge>> graph = new HashMap<>();

    public void addEdge(String u, String v, int w) {
        graph.computeIfAbsent(u, k -> new ArrayList<>()).add(new Edge(v, w));
        graph.computeIfAbsent(v, k -> new ArrayList<>()).add(new Edge(u, w));
    }

    public void shortestPath(String source, String target) {
        Map<String, Integer> dist = new HashMap<>();
        Map<String, String> prev = new HashMap<>();
        for (String v : graph.keySet()) dist.put(v, Integer.MAX_VALUE);
        dist.put(source, 0);

        // Lazy-deletion PQ: re-insert on relaxation, discard stale entries via visited set.
        PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingInt(dist::get));
        pq.offer(source);
        Set<String> visited = new HashSet<>();

        System.out.println("---- Dijkstra trace from " + source + " ----");
        while (!pq.isEmpty()) {
            String u = pq.poll();
            if (!visited.add(u)) continue;
            System.out.println("settle " + u + " (dist=" + dist.get(u) + ")");
            if (u.equals(target)) break;
            for (Edge e : graph.get(u)) {
                if (visited.contains(e.to)) continue;
                int alt = dist.get(u) + e.weight;
                if (alt < dist.get(e.to)) {
                    dist.put(e.to, alt);
                    prev.put(e.to, u);
                    pq.offer(e.to);
                    System.out.println("  relax " + u + "->" + e.to + ": dist=" + alt);
                }
            }
        }

        // Reconstruct path
        LinkedList<String> path = new LinkedList<>();
        String cur = target;
        while (cur != null) {
            path.addFirst(cur);
            cur = prev.get(cur);
        }
        System.out.println();
        System.out.println("Shortest path " + source + " -> " + target + ": "
                + String.join(" -> ", path));
        System.out.println("Total distance: " + dist.get(target));
    }

    public static void main(String[] args) {
        Dijkstra d = new Dijkstra();
        d.addEdge("Glasgow",   "Stirling",  50);
        d.addEdge("Glasgow",   "Edinburgh", 70);
        d.addEdge("Stirling",  "Edinburgh", 50);
        d.addEdge("Stirling",  "Perth",     40);
        d.addEdge("Edinburgh", "Perth",    100);
        d.addEdge("Perth",     "Dundee",    60);

        d.shortestPath("Edinburgh", "Dundee");
    }
}
import java.util.*;

public class Graph {

    static class Edge {
        int destination;
        int weight; // waktu tempuh dalam menit

        Edge(int destination, int weight) {
            this.destination = destination;
            this.weight = weight;
        }
    }

    private final int numVertices;
    private final List<List<Edge>> adjList;
    private final Station[] stations;
    private int edgeCount;

    public Graph(Station[] stations) {
        this.numVertices = stations.length;
        this.stations = stations;
        this.edgeCount = 0;
        adjList = new ArrayList<>();
        for (int i = 0; i < numVertices; i++) {
            adjList.add(new ArrayList<>());
        }
    }

    public void addEdge(int src, int dest, int weight) {
        adjList.get(src).add(new Edge(dest, weight));
        adjList.get(dest).add(new Edge(src, weight));
        edgeCount++;
    }

    // ===================== DIJKSTRA =====================
    // Mengembalikan jarak terpendek dari source ke semua node
    public int[] dijkstra(int source) {
        int[] dist = new int[numVertices];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[source] = 0;

        // PriorityQueue: [nodeId, jarak]
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
        pq.offer(new int[]{source, 0});

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int u = curr[0], d = curr[1];
            if (d > dist[u]) continue;
            for (Edge e : adjList.get(u)) {
                int newDist = dist[u] + e.weight;
                if (newDist < dist[e.destination]) {
                    dist[e.destination] = newDist;
                    pq.offer(new int[]{e.destination, newDist});
                }
            }
        }
        return dist;
    }

    // Dijkstra dengan rekonstruksi jalur
    public List<Integer> shortestPath(int src, int dest) {
        int[] dist = new int[numVertices];
        int[] prev = new int[numVertices];
        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(prev, -1);
        dist[src] = 0;

        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
        pq.offer(new int[]{src, 0});

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int u = curr[0], d = curr[1];
            if (d > dist[u]) continue;
            for (Edge e : adjList.get(u)) {
                int newDist = dist[u] + e.weight;
                if (newDist < dist[e.destination]) {
                    dist[e.destination] = newDist;
                    prev[e.destination] = u;
                    pq.offer(new int[]{e.destination, newDist});
                }
            }
        }

        List<Integer> path = new ArrayList<>();
        if (dist[dest] == Integer.MAX_VALUE) return path; // tidak terhubung

        for (int at = dest; at != -1; at = prev[at]) {
            path.add(0, at);
        }
        return path;
    }

    // Mendapatkan bobot edge antara dua node yang bersebelahan
    public int getEdgeWeight(int u, int v) {
        for (Edge e : adjList.get(u)) {
            if (e.destination == v) return e.weight;
        }
        return 0;
    }

    // ===================== BFS =====================
    public List<Integer> bfs(int source) {
        boolean[] visited = new boolean[numVertices];
        List<Integer> result = new ArrayList<>();
        Queue<Integer> queue = new LinkedList<>();

        visited[source] = true;
        queue.offer(source);

        while (!queue.isEmpty()) {
            int u = queue.poll();
            result.add(u);
            for (Edge e : adjList.get(u)) {
                if (!visited[e.destination]) {
                    visited[e.destination] = true;
                    queue.offer(e.destination);
                }
            }
        }
        return result;
    }

    // ===================== DFS =====================
    public List<Integer> dfs(int source) {
        boolean[] visited = new boolean[numVertices];
        List<Integer> result = new ArrayList<>();
        dfsRecursive(source, visited, result);
        return result;
    }

    private void dfsRecursive(int u, boolean[] visited, List<Integer> result) {
        visited[u] = true;
        result.add(u);
        for (Edge e : adjList.get(u)) {
            if (!visited[e.destination]) {
                dfsRecursive(e.destination, visited, result);
            }
        }
    }

    // ===================== GETTERS =====================
    public Station getStation(int id)         { return stations[id]; }
    public int getNumVertices()               { return numVertices; }
    public int getEdgeCount()                 { return edgeCount; }
    public List<Edge> getNeighbors(int id)    { return adjList.get(id); }
    public Station[] getAllStations()          { return stations; }

    // Derajat node (jumlah tetangga)
    public int degree(int id) { return adjList.get(id).size(); }

    // Cek apakah graph terhubung (semua node bisa dicapai dari node 0)
    public boolean isConnected() {
        return bfs(0).size() == numVertices;
    }
}

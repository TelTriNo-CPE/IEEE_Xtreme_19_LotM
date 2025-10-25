import java.util.*;

class Edge {
    int toNode;
    int risk;
    int time;
    public Edge(int e, int risk, int time) {
        this.toNode = e;
        this.risk = risk;
        this.time = time;
    }
}

class Node {
    int node;
    int risk;
    int time;
    public Node(int node, int risk, int time) {
        this.node = node;
        this.risk = risk;
        this.time = time;
    }
}

class Graph {
    int size;
    List<List<Edge>> adjList;
    public Graph(int n) {
        this.size = n;
        adjList = new ArrayList<>(n);
    }

    public void addEdge(int s, int e, int r, int t) {
        Edge edge1 = new Edge(e, r, t);
        Edge edge2 = new Edge(s, r, t);
        adjList.get(s).add(edge1);
        adjList.get(e).add(edge2);
    }

    public void findPath(int s, int e) {
        int[] risk = new int[size];
        int[] time = new int[size];
        PriorityQueue<Node> pq = new PriorityQueue<Node>((a, b) -> {
            if (a.risk == b.risk) 
            {
                return Integer.compare(a.time, b.time);
            } 
            return Integer.compare(a.risk, b.risk);});
        
        for (int i = 0; i < size; i++) {
            risk[i] = Integer.MAX_VALUE;
            time[i] = Integer.MAX_VALUE;
        }
        risk[s] = 0;
        time[s] = 0;
        pq.add(new Node(s, risk[s], time[s]));

        while (!pq.isEmpty()) {
            Node cur = pq.remove();

            for (Edge edge : adjList.get(cur.node)) {
                // risk check
                if (cur.risk + edge.risk < risk[edge.toNode]) {
                    risk[edge.toNode] = cur.risk + edge.risk;
                    time[edge.toNode] = cur.time + edge.time;
                    pq.add(new Node(edge.toNode, risk[edge.toNode], time[edge.toNode]));
                }
                // time check
                else if (cur.risk + edge.risk == risk[edge.toNode] && cur.time + edge.time < time[edge.toNode]) {
                    time[edge.toNode] = cur.time + edge.time;
                    pq.add(new Node(edge.toNode, risk[edge.toNode], time[edge.toNode])); 
                }
            }
        }

        System.out.println(risk[e] + " " + time[e]);
    }
}

class Case {
    int server;
    int link;
    Graph network;
    public Case(int n, int m) {
        this.server = n;
        this.link = m;
        this.network = new Graph(n);
    } 
}

class Main{
    public static void main(String args[]) {
        Scanner in = new Scanner(System.in);
        int T = in.nextInt();

        for (int i = 0; i < T; i++) {
            int N = in.nextInt();
            int M = in.nextInt();
            Case c = new Case(N, M);
            for (int j = 0; j < M; j++) {
                int u = in.nextInt();
                int v = in.nextInt();
                int W = in.nextInt();
                int R = in.nextInt();
                c.network.addEdge(u, v, R, W);
            }
            c.network.findPath(0, M-1);
        }

        in.close();
    }
}
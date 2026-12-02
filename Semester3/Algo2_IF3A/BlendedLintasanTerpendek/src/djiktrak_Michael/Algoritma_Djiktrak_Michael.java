package djiktrak_Michael;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.PriorityQueue;

public class Algoritma_Djiktrak_Michael {

	static class Edge_Michael {
        int src_Michael; // One of the nodes
        int nbr_Michael; // The second node forming the edge
        int wt_Michael;  // Weight of the edge

        Edge_Michael(int src_Michael, int nbr_Michael, int wt_Michael) {
            this.src_Michael = src_Michael;
            this.nbr_Michael = nbr_Michael;
            this.wt_Michael = wt_Michael;
        }
    }
	
	static class Pair_Michael implements Comparable<Pair_Michael> {
        int vtx_Michael;    // The vertex
        String psf_Michael; // The path from source node
        int wsf_Michael;    // The weight of the path

        Pair_Michael(int vtx_Michael, String psf_Michael, int wsf_Michael) {
            this.vtx_Michael = vtx_Michael;
            this.psf_Michael = psf_Michael;
            this.wsf_Michael = wsf_Michael;
        }

        // To compare two paths/routes, just compare their weights
        public int compareTo(Pair_Michael o_Michael) {
            return this.wsf_Michael - o_Michael.wsf_Michael;
        }
        
        public static void main(String[] args_Michael) throws Exception {
            BufferedReader br_Michael = new BufferedReader(new InputStreamReader(System.in));

            // Read the number of vertices.
            System.out.print("number of vertices = ");
            int vtces_Michael = Integer.parseInt(br_Michael.readLine());
            ArrayList<Edge_Michael>[] graph_Michael = new ArrayList[vtces_Michael + 1];
            for (int i_Michael = 0; i_Michael < vtces_Michael + 1; i_Michael++) {
                graph_Michael[i_Michael] = new ArrayList<>();
            }

            // Read the number of edges
            System.out.print("number of edges = ");
            int edges_Michael = Integer.parseInt(br_Michael.readLine());

            // Read the details of each of the edge.
            System.out.println("<edge> <edge> <weight>");
            for (int i_Michael = 0; i_Michael < edges_Michael; i_Michael++) {
                String[] parts_Michael = br_Michael.readLine().split(" ");
                int v1_Michael = Integer.parseInt(parts_Michael[0]);
                int v2_Michael = Integer.parseInt(parts_Michael[1]);
                int wt_Michael = Integer.parseInt(parts_Michael[2]);
                graph_Michael[v1_Michael].add(new Edge_Michael(v1_Michael, v2_Michael, wt_Michael));
                graph_Michael[v2_Michael].add(new Edge_Michael(v2_Michael, v1_Michael, wt_Michael));
            }

            // Input the source vertex
            System.out.print("Input Initial Node = ");
            int src_Michael = Integer.parseInt(br_Michael.readLine());

            boolean[] visited_Michael = new boolean[vtces_Michael + 1];
            // Priority Queue to hold the pairs.
            PriorityQueue<Pair_Michael> pq_Michael = new PriorityQueue<>();
            pq_Michael.add(new Pair_Michael(src_Michael, src_Michael + "", 0));

            // Iterate till the priority queue is not empty
            System.out.println("\nShortest Path Problem with Dijkstra's Algorithm");
            while (pq_Michael.size() > 0) {
                // Remove the top vertex or the lowest path end point
                Pair_Michael rem_Michael = pq_Michael.remove();

                if (visited_Michael[rem_Michael.vtx_Michael] == true) {
                    continue;
                }
                // If the vertex is not visited, mark it visited as
                // the shortest path to the vertex is found.
                visited_Michael[rem_Michael.vtx_Michael] = true;
                System.out.println(rem_Michael.vtx_Michael + " via " + rem_Michael.psf_Michael + " @ " + rem_Michael.wsf_Michael);

                // For each adjacent node of the vertex,
                // Relax the distance to the adjacent edge
                for (Edge_Michael e_Michael : graph_Michael[rem_Michael.vtx_Michael]) {
                    if (visited_Michael[e_Michael.nbr_Michael] == false) {
                        pq_Michael.add(new Pair_Michael(e_Michael.nbr_Michael, rem_Michael.psf_Michael + "->" + e_Michael.nbr_Michael, rem_Michael.wsf_Michael + e_Michael.wt_Michael));
                    }
                }
            }
        }
    }
	
}
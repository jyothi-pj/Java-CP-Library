import java.util.*;

public class BFS {

    static void bfs(int src, ArrayList<Integer>[] graph) {

        boolean[] vis = new boolean[graph.length];

        Queue<Integer> q = new LinkedList<>();

        q.offer(src);

        vis[src] = true;

        while (!q.isEmpty()) {

            int node = q.poll();

            for (int next : graph[node]) {

                if (!vis[next]) {

                    vis[next] = true;
                    q.offer(next);

                }
            }
        }
    }
}

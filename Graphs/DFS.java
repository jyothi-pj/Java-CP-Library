import java.util.*;

public class DFS {

    static void dfs(int node,
                    ArrayList<Integer>[] graph,
                    boolean[] vis) {

        vis[node] = true;

        for (int next : graph[node])

            if (!vis[next])

                dfs(next, graph, vis);

    }
}

package graphLearning;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class GraphDemo {

	static void dfs(int node, List<List<Integer>> graph, boolean[] visited) {
		visited[node] = true;

		System.out.print(node + " ");
		for (int neighbor : graph.get(node)) {
			if (!visited[neighbor]) {
				dfs(neighbor, graph, visited);
			}

		}

	}

	static void bfs(int start, List<List<Integer>> graph, boolean[] visited) {
		
		  Queue<Integer> queue = new LinkedList<>();
		  queue.offer(start);
		  
		 visited[start]=true;
		 
		 while(!queue.isEmpty()) {
			 
			 int node=queue.poll();
			 
			 System.out.print(node + " ");
			 
			 for(int neighbor:graph.get(node)) {
				if(!visited[neighbor]) {
					visited[neighbor]=true;
					queue.offer(neighbor);
				}
				 
				 
			 }
			 
			 
		 }
		  
	}

	public static void main(String[] args) {
		int n = 5;
		List<List<Integer>> graph = new ArrayList<List<Integer>>();
		for (int i = 0; i < n; i++) {
			graph.add(new ArrayList<>());
		}
		graph.get(0).add(1);
		graph.get(1).add(0);

		graph.get(0).add(2);
		graph.get(2).add(0);

		graph.get(1).add(3);
		graph.get(3).add(1);

		graph.get(1).add(4);
		graph.get(4).add(1);

		//System.out.println(graph);
		boolean[] visited = new boolean[n];
		// dfs(0, graph, visited);
		bfs(0, graph, visited);
	}

}

import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class Graph {
	static class Adjacent{
		private int vertex;
		private int weight;
		public Adjacent(int v, int w) {
			vertex = v;
			weight = w;
		}
	}
	private int vertexCount;
	private int edgeCount;
	private List<Adjacent> adjList[];
	public Graph(int v) {
		vertexCount = v;
		adjList = new List[v];
		for(int i = 0 ; i < v ; i++)
			adjList[i] = new LinkedList<Adjacent>();
	}
	
	public void accept(Scanner sc) {
		System.out.print("Enter edge count : ");
		edgeCount = sc.nextInt();
		System.out.println("Enter edges (start, end, wt) : ");
		for(int i = 0 ; i < edgeCount ; i++) {
			int start = sc.nextInt();
			int end = sc.nextInt();
			int wt = sc.nextInt();
			adjList[start].add(new Adjacent(end, wt));
			adjList[end].add(new Adjacent(start, wt));		// comment this line for directed graph
		}
	}
	
	public void print() {
		System.out.println("Graph : ");
		for(int u = 0 ; u < vertexCount ; u++) {
			System.out.print(u + " : ");
			for(Adjacent v : adjList[u])
				System.out.print(" " + v.vertex + "(" + v.weight + ")");
			System.out.println("");
		}
	}
}











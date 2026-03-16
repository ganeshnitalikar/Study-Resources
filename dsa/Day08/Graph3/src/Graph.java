import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class Graph {
	private int vertexCount;
	private int edgeCount;
	private List<Integer> adjList[];
	public Graph(int v) {
		vertexCount = v;
		adjList = new List[v];
		for(int i = 0 ; i < v ; i++)
			adjList[i] = new LinkedList<Integer>();
	}
	
	public void accept(Scanner sc) {
		System.out.print("Enter edge count : ");
		edgeCount = sc.nextInt();
		System.out.println("Enter edges (start, end) : ");
		for(int i = 0 ; i < edgeCount ; i++) {
			int start = sc.nextInt();
			int end = sc.nextInt();
			adjList[start].add(end);
			adjList[end].add(start);		// comment this line for directed graph
		}
	}
	
	public void print() {
		System.out.println("Graph : ");
		for(int u = 0 ; u < vertexCount ; u++) {
			System.out.print(u + " : ");
			for(Integer v : adjList[u])
				System.out.print(" " + v);
			System.out.println("");
		}
	}
}











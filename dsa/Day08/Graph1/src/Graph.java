import java.util.Scanner;

public class Graph {
	private int vertexCount;
	private int edgeCount;
	private boolean adjMat[][];
	public Graph(int v) {
		vertexCount = v;
		adjMat = new boolean[v][v];
	}
	
	public void accept(Scanner sc) {
		System.out.print("Enter edge count : ");
		edgeCount = sc.nextInt();
		System.out.println("Enter edges (start, end) : ");
		for(int i = 0 ; i < edgeCount ; i++) {
			int start = sc.nextInt();
			int end = sc.nextInt();
			adjMat[start][end] = true;
			adjMat[end][start] = true;		// comment this line for directed graph
		}
	}
	
	public void print() {
		System.out.println("Graph : ");
		for(int u = 0 ; u < vertexCount ; u++) {
			for(int v = 0 ; v < vertexCount ; v++)
				System.out.print(" " + (adjMat[u][v] ? "1" : "0"));
			System.out.println("");
		}
	}
}











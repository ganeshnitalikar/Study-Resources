import java.util.Scanner;

public class Graph {
	private final int INF = 999;
	private int vertexCount;
	private int edgeCount;
	private int adjMat[][];
	public Graph(int vCount) {
		vertexCount = vCount;
		adjMat = new int[vertexCount][vertexCount];
		for(int u = 0 ; u < vertexCount ; u++)
			for(int v = 0 ; v < vertexCount ; v++)
				adjMat[u][v] = INF;
	}
	
	public void accept(Scanner sc) {
		System.out.print("Enter edge count : ");
		edgeCount = sc.nextInt();
		System.out.println("Enter edges (start, end, wt) : ");
		for(int i = 0 ; i < edgeCount ; i++) {
			int start = sc.nextInt();
			int end = sc.nextInt();
			int wt = sc.nextInt();
			adjMat[start][end] = wt;
			adjMat[end][start] = wt;		// comment this line for directed graph
		}
	}
	
	public void print() {
		System.out.println("Graph : ");
		for(int u = 0 ; u < vertexCount ; u++) {
			for(int v = 0 ; v < vertexCount ; v++)
				System.out.print("\t" + adjMat[u][v]);
			System.out.println("");
		}
	}
	
	private int findMinKeyVertex(int keys[], boolean mst[]) {
		int minKey = INF, minKeyVertex = -1;
		for(int i = 0 ; i < vertexCount ; i++) {
			if(!mst[i] && keys[i] < minKey) {
				minKey = keys[i];
				minKeyVertex = i;
			}
		}
		return minKeyVertex;
	}
	
	public void primsMST(int start) {
		//1. create a set to keep track of MST
		boolean mst[] = new boolean[vertexCount];
		//2. create an array to keep track of parents
		int parents[] = new int[vertexCount];
		//3. create an array to maintain keys of vertices
		int keys[] = new int[vertexCount];
		// set parent of each vertex as -1 and key as INF
		for(int i = 0 ; i < vertexCount ; i++) {
			parents[i] = -1;
			keys[i] = INF;
			mst[i] = false;
		}
		// make key of start vertex 0
		keys[start] = 0;
		//4. while all vertices are not added into MST
		int count = 0;
		while(count < vertexCount) {
			//4.1 pick min key vertex which is not added into mst
			int u = findMinKeyVertex(keys, mst);
			//4.2 add picked vertex into MST
			mst[u] = true;
			//4.3 increment count
			count++;
			//4.4 update keys and parents of adjacents
			for(int v = 0 ; v < vertexCount ; v++) {
				if(!mst[v] && adjMat[u][v] != INF && adjMat[u][v] < keys[v]) {
					keys[v]  =adjMat[u][v];
					parents[v] = u;
				}
			}
		}
		
		int wt = 0;
		System.out.print("MST : ");
		for(int i = 0 ; i < vertexCount ; i++) {
			System.out.println("(" + parents[i] + "," + i + ")");
			wt += keys[i];
		}
		System.out.println("");
		System.out.println("Wt : " + wt);
	}
	
	
}




















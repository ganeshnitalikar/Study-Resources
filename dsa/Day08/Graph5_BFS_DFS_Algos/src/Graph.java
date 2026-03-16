import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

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
	
	public void DFSTraversal(int start) {
		//0. create stack to push and array to mark vertices
		Stack<Integer> st = new Stack<Integer>();
		boolean marked[] = new boolean[vertexCount];
		//1. choose start vertex - start
		//2. push start vertex on stack and mark it
		st.push(start);
		marked[start] = true;
		System.out.print("DFS Traversal : ");
		while(!st.isEmpty()) {
			//3. pop vertex from stack
			int u = st.pop();
			//4. visit/print popped vertex
			System.out.print(" " + u);
			//5. push all non marked adjacents in stack and mark then
			for(int v = 0 ; v < vertexCount ; v++) {
				if(!marked[v] && adjMat[u][v]) {
					st.push(v);
					marked[v] = true;
				}
			}
		}//6. repeat step 3 to 5 till stack is not empty
		System.out.println("");
	}
	
	public void BFSTraversal(int start) {
		//0. create queue to push and array to mark vertices
		Queue<Integer> q = new LinkedList<Integer>();
		boolean marked[] = new boolean[vertexCount];
		//1. choose start vertex - start
		//2. push start vertex on queue and mark it
		q.offer(start);
		marked[start] = true;
		System.out.print("BFS Traversal : ");
		while(!q.isEmpty()) {
			//3. pop vertex from queue
			int u = q.poll();
			//4. visit/print popped vertex
			System.out.print(" " + u);
			//5. push all non marked adjacents in queue and mark then
			for(int v = 0 ; v < vertexCount ; v++) {
				if(!marked[v] && adjMat[u][v]) {
					q.offer(v);
					marked[v] = true;
				}
			}
		}//6. repeat step 3 to 5 till stack is not empty
		System.out.println("");
	}
}











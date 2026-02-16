import java.util.*;
public class temp {
   
    ArrayList<LinkedList <Node>> nodes;
    int[][] matrix;

    temp(int size){
        nodes = new ArrayList<>();
    }
    public void addNode(Node node){
        LinkedList<Node> currentList = new LinkedList<>();
        currentList.add(node);
        nodes.add(currentList);
    }
    public void addEdge(int src, int dst){
        LinkedList<Node> currentList = nodes.get(src);
        Node dstNode = nodes.get(dst).get(0);
        currentList.add(dstNode);
    }
    public boolean checkEdge(int src, int dst) {
        LinkedList<Node> currentList = nodes.get(src);
        Node dstNode = nodes.get(dst).get(0);
        for(Node node: currentList) {
            if(node == dstNode) {
                return true;
            }
        }
        return false;
    }
    public void depthFirstSearch(int src) {
        boolean [] visited = new boolean[matrix.length];
        dFSVisited(src, visited);
    }
   
    private void dFSVisited(int src, boolean [] visited) {
        if(visited[src]) {
            return;
        }
        else {
            visited[src] = true;
        }
        for(int i = 0; i<matrix[src].length; i++) {
            if(matrix[src][i] ==1) {
                dFSVisited(i, visited);
            }
        }
    }
    private void checkpath () {
        for(LinkedList<Node> currentList: nodes) {
            for(Node node: currentList) {
                System.out.print(node.data + " ");
            }System.out.println();

        }
    }
}

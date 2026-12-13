package Lec46;

import java.util.*;

import Lec38.HashMap;

public class Clone_Graph {

	class Node {
		public int val;
		public List<Node> neighbors;

		public Node() {
			val = 0;
			neighbors = new ArrayList<Node>();
		}

		public Node(int _val) {
			val = _val;
			neighbors = new ArrayList<Node>();
		}

		public Node(int _val, ArrayList<Node> _neighbors) {
			val = _val;
			neighbors = _neighbors;
		}
	}

	class Solution {
		public Node cloneGraph(Node node) {
			HashMap<Node, Node> visited = new HashMap<>();
			visited.put(node, new Node(node.val));
			Queue<Node> q = new LinkedList<>();
			q.add(node);
			while (!q.isEmpty()) {
				Node p = q.poll();
				for (Node nbrs : p.neighbors) {
					if (!visited.containsKey(nbrs)) {
						Node nn = new Node(nbrs.val);
						visited.put(nbrs, nn);
						q.add(nbrs);
					}
					visited.get(p).neighbors.add(visited.get(nbrs));// Clone add hoga
			//		visited.get(p).neighbors.add(nbrs);// Orignal hota
				}

			}
			return visited.get(node);

		}
	}

}

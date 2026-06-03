package treelearning;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class TreeDemo {

	// Tree Traversal
	/*
	 * 5 / \ 4 8 / / \ 11 13 4 / \ / \ 7 2 5 1
	 * 
	 */

	public static void preOrder(TreeNode root) {
		if (root == null) {
			return;
		}

		System.out.print(root.value + " ");
		preOrder(root.left);
		preOrder(root.right);

	}

	public static void inOrder(TreeNode root) {
		if (root == null) {
			return;
		}

		inOrder(root.left);
		System.out.print(root.value + " ");
		inOrder(root.right);

	}

	public static void postOrder(TreeNode root) {
		if (root == null) {
			return;
		}

		postOrder(root.left);
		postOrder(root.right);
		System.out.print(root.value + " ");

	}

	public static TreeNode insertLevelOrder(int[] arr, int i) {
		TreeNode root = null;

		if (i < arr.length) {
			root = new TreeNode(arr[i]);
			root.left = insertLevelOrder(arr, 2 * i + 1);
			root.right = insertLevelOrder(arr, 2 * i + 2);

		}

		return root;
	}

	// Same Tree: Check if two trees are structurally identical with the same node
	// values.

	public static boolean isTreeIdentical(TreeNode p, TreeNode q) {
		if (p == null && q == null) {
			return true;

		}
		if (p == null || q == null || p.value != q.value) {
			return false;
		}
		boolean left = isTreeIdentical(p.left, q.left);
		System.out.println(left);

		return isTreeIdentical(p.left, q.left) && isTreeIdentical(p.right, q.right);
	}

	public static boolean isMirrorTree(TreeNode p, TreeNode q) {
		if (p == null && q == null) {
			return true;

		}
		if (p == null || q == null || p.value != q.value) {
			return false;
		}

		return isMirrorTree(p.left, q.right) && isMirrorTree(p.right, q.left);
	}

	public static int totalNodes(TreeNode root) {

		if (root == null) {
			return 0;
		}

		int left = totalNodes(root.left);
		int right = totalNodes(root.right);
		return 1 + left + right;
	}

	public static int totalSum(TreeNode root) {

		if (root == null) {
			return 0;
		}

		int left = totalSum(root.left);

		int right = totalSum(root.right);
		return root.value + left + right;
	}

	// Find the longest path from the root to a leaf.
	public static int maxDepth(TreeNode root) {
		if (root == null) {
			return 0;
		}
		int left = maxDepth(root.left);
		int right = maxDepth(root.right);
		return 1 + Math.max(left, right);
	}

	public static List<List<Integer>> pathSum(TreeNode root, int targetSum) {
		List<List<Integer>> result = new ArrayList<List<Integer>>();

		findPaths(root, targetSum, new ArrayList<Integer>(), result);
		return result;

	}

	/*
	 * 
	 * public static Node insert(Node root, int data) { if(root == null) { return
	 * new Node(data); } else { Node cur; if(data <= root.data) { cur =
	 * insert(root.left, data); root.left = cur; } else { cur = insert(root.right,
	 * data); root.right = cur; } return root; } }
	 */
	public static void findPaths(TreeNode root, int sum, List<Integer> currentPath, List<List<Integer>> result) {
		if (root == null) {
			return;
		}

		currentPath.add(root.value);

		if (root.left == null && root.right == null && root.value == sum) {
			result.add(currentPath);
		} else {
			findPaths(root.left, root.value - sum, currentPath, result);
			findPaths(root.right, root.value - sum, currentPath, result);
		}

		currentPath.remove(currentPath.size() - 1);
	}

	public static void paths(TreeNode root, List<Integer> path) {
		if (root == null) {
			return;
		}

		path.add(root.value);
		if (root.left == null && root.right == null) {
			System.out.println(path);
		}
		paths(root.left, path);
		paths(root.right, path);

		path.remove(path.size() - 1);
	}

	// level order traversal

	/*
	 * 
	 * public static void levelOrder(Node root) { if(root==null){ return ; }
	 * Queue<Node> q = new ArrayDeque<>(); q.offer(root); while(!q.isEmpty()){ int
	 * size = q.size(); for(int i=0;i<size;i++){
	 * 
	 * Node node=q.poll(); System.out.print(node.data+ " "); if(node.left!=null){
	 * q.offer(node.left); } if(node.right!=null){ q.offer(node.right); } } }
	 * 
	 * }
	 */

	public static boolean checkBST(TreeNode root) {
		Stack<TreeNode> stack = new Stack<>();
		TreeNode curr = root;
		TreeNode prev = null;

		while (curr != null || !stack.isEmpty()) {
			while (curr != null) {
				stack.push(curr);
				curr = curr.left;
			}
			curr = stack.pop();

			// If current value is not greater than previous, it's not a BST
			if (prev != null && curr.value <= prev.value)
				return false;

			prev = curr;
			curr = curr.right;
		}
		return true;
	}

	public static void main(String[] args) {
		TreeNode root = new TreeNode(5);
		root.left = new TreeNode(4);
		root.right = new TreeNode(8);
		root.left.left = new TreeNode(11);
		root.right.left = new TreeNode(13);
		root.right.right = new TreeNode(4);
		root.left.left.left = new TreeNode(7);
		root.left.left.right = new TreeNode(2);
		root.right.right.left = new TreeNode(5);
		root.right.right.right = new TreeNode(1);

		// System.out.println("PreOrder:");
		// preOrder(root);
		// System.out.println();
		// System.out.println("InOrder:");
		// inOrder(root);
		// System.out.println();
		// System.out.println("PostOrder:");
		// postOrder(root);

		int arr[] = { 1, 2, 3, 4, 5, 6, 6, 6, 6 };
		// Test Case: Input: root = [] | Output: [1, 3, 2].
		// TreeNode arrroot = insertLevelOrder(arr, 0);

		// System.out.println("PreOrder:");
		// preOrder(arrroot);
		// System.out.println();
		// System.out.println("Max depth :" + maxDepth(root));

		TreeNode p = insertLevelOrder(new int[] { 1, 2, 3 }, 0);
		TreeNode q = insertLevelOrder(new int[] { 1, 3, 2 }, 0);
		// preOrder(p);
		// preOrder(q);

		// System.out.println(isTreeIdentical(p, q));
		// System.out.println(isMirrorTree(p, q));
		// System.out.println(totalNodes(root));
		// System.out.println(totalSum(root));

		// paths(root, new ArrayList<Integer>());

		System.out.println(pathSum(root, 22));
		System.out.println(checkBST(root)?"Yes ":"No");

	}

}

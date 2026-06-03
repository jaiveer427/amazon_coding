package treelearning;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

/*
 * 
 5
/ \
4   8
/   / \
11  13  4
/  \     / \
7    2   5   1
  */

public class DFSDemo {

	private static void printIndent(int level) {
		for (int i = 0; i < level; i++)
			System.out.print("  ");
	}

	public static void printTree(TreeNode root, String prefix, boolean isLeft) {
		if (root == null)
			return;

		System.out.println(prefix + (isLeft ? "├── " : "└── ") + root.value);
		printTree(root.left, prefix + (isLeft ? "│   " : "    "), true);
		printTree(root.right, prefix + (isLeft ? "│   " : "    "), false);
	}

	public static void preOrder(TreeNode root, int level) {
		if (root == null) {
			return;
		}
		System.out.print(root.value + " ");
		preOrder(root.left, level + 1);
		preOrder(root.right, level + 1);

	}

	public static void inOrder(TreeNode root, int level) {
		if (root == null) {
			return;
		}
		inOrder(root.left, level + 1);

		System.out.print(root.value + " ");

		inOrder(root.right, level + 1);

	}

	public static void postOrder(TreeNode root, int level) {
		if (root == null) {
			return;
		}

		postOrder(root.left, level + 1);
		postOrder(root.right, level + 1);

		System.out.print(root.value + " ");

	}

	public static List<List<Integer>> BFSTraverse(TreeNode root) {
		List<List<Integer>> res = new ArrayList<List<Integer>>();

		if (root == null) {
			return res;
		}

		Queue<TreeNode> q = new ArrayDeque<>();
		q.offer(root);

		while (!q.isEmpty()) {

			int size = q.size();

			List<Integer> list = new ArrayList<Integer>(size);

			for (int i = 0; i < size; i++) {
				TreeNode node = q.poll();

				list.add(node.value);

				if (node.left != null) {
					q.offer(node.left);
				}
				if (node.right != null) {
					q.offer(node.right);
				}

			}
			res.add(list);

		}
		return res;
	}

	// How many nodes exist below me?

	public static int countNodes(TreeNode root) {

		if (root == null) {

			return 0;
		}

		int leftCount = countNodes(root.left);
		// System.out.println("Node " + root.value + " has " + leftCount + " nodes below
		// it on the left");
		int rightCount = countNodes(root.right);
		return 1 + leftCount + rightCount;

	}

	public static int countNodesIterative(TreeNode root) {
		if (root == null) {
			return 0;
		}

		int count = 0;
		Queue<TreeNode> q = new ArrayDeque<>();
		q.offer(root);

		while (!q.isEmpty()) {
			TreeNode node = q.poll();
			count++;

			if (node.left != null) {
				q.offer(node.left);
			}
			if (node.right != null) {
				q.offer(node.right);
			}
		}
		return count;
	}

	public static int nodeSum(TreeNode root) {
		if (root == null) {
			return 0;
		}

		int leftSum = nodeSum(root.left);
		int rightSum = nodeSum(root.right);

		return root.value + leftSum + rightSum;
	}

	// Maximum Depth

	public static int maxDepth(TreeNode root) {
		if (root == null) {
			return 0;
		}
		int leftDepth = maxDepth(root.left);
		int rightDepth = maxDepth(root.right);
		return 1 + Math.max(leftDepth, rightDepth);

	}

	public static boolean hasTargetSum(TreeNode root, int target) {
		if (root == null) {
			return false;
		}
		if (root.left == null && root.right == null) {
			return target == root.value;
		}

		int remainingTarget = target - root.value;
		boolean leftHasSum = hasTargetSum(root.left, remainingTarget);
		boolean rightHasSum = hasTargetSum(root.right, remainingTarget);
		return leftHasSum || rightHasSum;

	}

	public static void paths(TreeNode root, List<Integer> path) {
		if (root == null) {
			return;
		}
		if (root.left == null && root.right == null) {
			System.out.println(path);
		}
		path.add(root.value);

		paths(root.left, path);
		paths(root.right, path);

		path.remove(path.size() - 1);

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

		// preOrder(root, 0);
		// System.out.println();
		// inOrder(root, 0);
		// System.out.println();
		// postOrder(root, 0);

		// System.out.println(BFSTraverse(root));
		// System.out.println(countNodes(root));
		// System.out.println(nodeSum(root));
		// System.out.println(maxDepth(root));
		// System.out.println(countNodesIterative(root));

	// System.out.println(hasTargetSum(root, 27));
		paths(root,new ArrayList<Integer>());

	}

}

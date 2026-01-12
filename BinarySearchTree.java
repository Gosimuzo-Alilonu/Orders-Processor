package implementation;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.TreeSet;

public class BinarySearchTree<K, V> {
	/*
	 * You may not modify the Node class and may not add any instance nor static
	 * variables to the BinarySearchTree class.
	 */
	private class Node {
		private K key;
		private V value;
		private Node left, right;

		private Node(K key, V value) {
			this.key = key;
			this.value = value;
		}
	}

	private Node root;
	private int treeSize, maxEntries;
	private Comparator<K> comparator;

	public BinarySearchTree(Comparator<K> comparator, int maxEntries) {
		this.comparator = comparator;
		this.maxEntries = maxEntries;
		root = null;
		treeSize = 0;
	}

	public BinarySearchTree<K, V> add(K key, V value) throws TreeIsFullException {
		Node add = new Node(key, value);
		if (key == null || value == null) {
			throw new IllegalArgumentException("Cannot add this value");
		}
		if (root == null) {
			root = add;
			treeSize++;
		} else if (comparator.compare(key, root.key) == 0) {
			add.left = root.left;
			add.right = root.right;
			root = add;
		} else {
			Node parent = getParent(key, root);
			KeyValuePair<K, V> pair = find(key);
			Node found = pair == null ? null : new Node(pair.getKey(), pair.getValue());
			if (found == null || !found.key.equals(key)) {
				if (parent == null) {
					throw new IllegalArgumentException("Parent should not be null");
				}
				if (comparator.compare(key, parent.key) < 0) {
					parent.left = add;
				} else {
					parent.right = add;
				}
				add.left = found == null ? null : found.left;
				add.right = found == null ? null : found.right;
				treeSize++;
			} else {
				if (parent == null) {
					throw new IllegalArgumentException("Parent should not be null");
				}
				if (comparator.compare(key, parent.key) < 0) {
					parent.left = new Node(key, value);
				} else {
					parent.right = new Node(key, value);
				}
			}
		}
		if (isFull()) {
			throw new TreeIsFullException("Max Entries has been reached");
		}

		return this;
	}

	public String toString() {
		if (isEmpty()) {
			return "EMPTY TREE";
		}
		return stringAux(root, "");
	}

	/*
	 * Recursive auxiliary method to the toString method. Traverses the tree
	 * and adds to a String the proper layout of a node.toString()
	 */
	private String stringAux(Node node, String str) {
		if (node.left != null) {
			str = stringAux(node.left, str);
		}
		str += "{" + node.key + ":" + node.value + "}";
		if (node.right != null) {
			str = stringAux(node.right, str);
		}
		return str;
	}

	/*
	 * Returns the parent of the key value. If a key is equal to that of one of its
	 * children, a Node of that key is returned.
	 */
	private Node getParent(K key, Node pointer) {
		if ((pointer.left != null && comparator.compare(key, pointer.left.key) == 0)
				|| (pointer.right != null && comparator.compare(key, pointer.right.key) == 0)) {
			return pointer;
		}
		if (comparator.compare(key, pointer.key) < 0) {
			return pointer.left == null ? pointer : getParent(key, pointer.left);
		}
		if (comparator.compare(key, pointer.key) > 0) {
			return pointer.right == null ? pointer : getParent(key, pointer.right);
		}
		return null;
	}

	/* Provided: */
	public boolean isEmpty() {
		return root == null;
	}

	/* Provided: */
	public int size() {
		return treeSize;
	}

	/* Provided: */
	public boolean isFull() {
		return treeSize == maxEntries;
	}

	public KeyValuePair<K, V> getMinimumKeyValue() throws TreeIsEmptyException {
		if (isEmpty()) {
			throw new TreeIsEmptyException("Cannot get minimum of an empty tree");
		}
		return getMinAux(root);
	}

	/*
	 * Recursive auxiliary method to getMinimumKeyValue method. Returns when
	 * min.left == null else the method is called again.
	 */
	private KeyValuePair<K, V> getMinAux(Node min) {
		if (min.left == null) {
			return new KeyValuePair<K, V>(min.key, min.value);
		}
		return getMinAux(min.left);
	}

	public KeyValuePair<K, V> getMaximumKeyValue() throws TreeIsEmptyException {
		if (isEmpty()) {
			throw new TreeIsEmptyException("Cannot get minimum of an empty tree");
		}
		return getMaxAux(root);
	}

	/*
	 * Recursive auxiliary method to getMaximumKeyValue method. Returns when
	 * max.right == null else the method is called again.
	 */
	private KeyValuePair<K, V> getMaxAux(Node max) {
		if (max.right == null) {
			return new KeyValuePair<K, V>(max.key, max.value);
		}
		return getMaxAux(max.right);
	}

	public KeyValuePair<K, V> find(K key) {
		return findAux(key, root);
	}

	/*
	 * Recursive auxiliary method to find method. Uses comparator to find a key,
	 * returns null if not found and a KeyValuePair if found
	 */
	private KeyValuePair<K, V> findAux(K key, Node pointer) {
		if (comparator.compare(key, pointer.key) < 0) {
			return pointer.left == null ? null : findAux(key, pointer.left);
		}
		if (comparator.compare(key, pointer.key) > 0) {
			return pointer.right == null ? null : findAux(key, pointer.right);
		}
		if (comparator.compare(key, pointer.key) == 0) {
			return new KeyValuePair(key, pointer.value);
		}
		return null;
	}

	public BinarySearchTree<K, V> delete(K key) throws TreeIsEmptyException {
		if (isEmpty()) {
			throw new TreeIsEmptyException("Cannot delete from empty tree");
		}
		if (key == null) {
			throw new IllegalArgumentException("Key is null");
		}
		if (find(key) == null) {
			return this;
		}
		if (comparator.compare(key, root.key) == 0) {
			Node replace = root.left == null ? root.right : root.left;
			if (replace == null) {
				throw new IllegalArgumentException("Removed - only value");
			}
			boolean left = replace == root.left;
			KeyValuePair<K, V> remPair = left ? getMaxAux(replace) : getMinAux(replace);
			replace = new Node(remPair.getKey(), remPair.getValue());
			if (left) {
				replace.right = root.right;
			} else {
				replace.left = root.left;
			}
			root = replace;
			treeSize--;
		} else {
			Node parent = getParent(key, root);
			if (comparator.compare(key, parent.key) < 0) {
				parent.left = parent.left.left;
			} else if (comparator.compare(key, parent.key) > 0) {
				parent.right = parent.right.right;
			} else {
				throw new IllegalArgumentException("Key should not be equal to parent key");
			}
			treeSize--;
		}
		return this;
	}

	public void processInorder(Callback<K, V> callback) {
		if (callback == null) {
			throw new IllegalArgumentException("Callback is null");
		}
		try {
			processAux(root, callback);
		} catch (Exception e) {
			System.err.println();
		}
	}

	/*
	 * Recursive auxiliary method to processInorder. Traverses tree in order, only
	 * when a child is null is that route considered finished and callback process
	 * is enacted.
	 */
	private Node processAux(Node val, Callback<K, V> callback) throws TreeIsEmptyException {
		if (isEmpty()) {
			throw new TreeIsEmptyException("Tree is empty");
		}
		if (val.left != null) {
			processAux(val.left, callback);
		}
		callback.process(val.key, val.value);
		if (val.right != null) {
			processAux(val.right, callback);
		}
		return val;

	}

	public BinarySearchTree<K, V> subTree(K lowerLimit, K upperLimit) {
		if (lowerLimit == null || upperLimit == null || comparator.compare(lowerLimit, upperLimit) > 0) {
			throw new IllegalArgumentException("Invalid arguments");
		}
		BinarySearchTree<K, V> bst = new BinarySearchTree<>(comparator, maxEntries);
		subAux(lowerLimit, upperLimit, bst, root);
		return bst;

	}

	/*
	 * Recursive auxiliary method to SubTree. Compares the node to the high and low
	 * to make sure it's valid, if so it's added and its children are checked. If
	 * the node is not in range, its children are then passed through. If a value is
	 * too large, its left child is still check and if a value is too small, its
	 * right child is still checked.
	 */
	private Node subAux(K low, K high, BinarySearchTree<K, V> tree, Node pointer) {
		int pointH = comparator.compare(pointer.key, high);
		int pointL = comparator.compare(pointer.key, low);
		if (pointH <= 0 && pointL >= 0) {
			try {
				tree.add(pointer.key, pointer.value);
				if (pointer.left != null && comparator.compare(pointer.left.key, low) >= 0) {
					subAux(low, high, tree, pointer.left);
				} else if (pointer.left != null && pointer.left.right != null) {
					subAux(low, high, tree, pointer.left.right);
				}
				if (pointer.right != null && comparator.compare(pointer.right.key, high) <= 0) {
					subAux(low, high, tree, pointer.right);
				} else if (pointer.right != null && pointer.right.left != null) {
					subAux(low, high, tree, pointer.right.left);
				}
				return pointer;
			} catch (Exception e) {
				System.err.println();
			}
		} else if (pointH >= 0 && pointer.left != null) {
			subAux(low, high, tree, pointer.left);
		} else if (pointL <= 0 && pointer.right != null) {
			subAux(low, high, tree, pointer.right);
		}
		return pointer;
	}

	public TreeSet<V> getLeavesValues() {
		TreeSet<V> set = new TreeSet<>();
		try {
			ArrayList<V> arr = new ArrayList<>();
			leavesAux(arr, root);
			set.addAll(arr);

		} catch (Exception e) {
			System.err.println();
		}
		return set;
	}

	/*
	 * Recursive auxiliary to getLeavesValues, adds values to the Collection when
	 * it has no children or when its left and right are null, any other case calls
	 * the method on its right and left children
	 */
	public void leavesAux(ArrayList<V> arr, Node pointer) {
		if (pointer.left == null && pointer.right == null) {
			arr.add(pointer.value);
		}
		if (pointer.left != null) {
			leavesAux(arr, pointer.left);
		}
		if (pointer.right != null) {
			leavesAux(arr, pointer.right);
		}
	}
}

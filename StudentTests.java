package tests;

import static org.junit.Assert.*;

import java.util.Comparator;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

import implementation.BinarySearchTree;
import implementation.GetDataIntoArrays;
import implementation.KeyValuePair;
import implementation.TreeIsFullException;

/* The following directive executes tests in sorted order */
@FixMethodOrder(MethodSorters.NAME_ASCENDING)

public class StudentTests {

	/* Remove the following test and add your tests */
	@Test
	public void add_toString_Basics() {
		Comparator<Integer> comp = Comparator.naturalOrder();
		BinarySearchTree<Integer, String> bst = new BinarySearchTree<>(comp, 20);

		try {
			bst.add(20, "twenty");
			bst.add(10, "ten");
			bst.add(15, "fifteen");
			bst.add(8, "eight");
			bst.add(9, "nine");

			bst.add(22, "twenty two");
			bst.add(28, "twenty eight");
			bst.add(25, "twenty five");
			bst.add(25, "twenty-five");
			bst.add(24, "twenty four");
			bst.add(21, "twenty one");
		} catch (TreeIsFullException e) {
			System.err.println();
		}

		// System.out.println(bst.toString());
	}

	@Test
	public void getMinMax() {
		Comparator<Integer> comp = Comparator.naturalOrder();
		BinarySearchTree<Integer, String> bst = new BinarySearchTree<>(comp, 20);

		try {
			bst.add(20, "twenty");
			bst.add(10, "ten");
			bst.add(15, "fifteen");
			bst.add(8, "eight");
			bst.add(9, "nine");

			bst.add(22, "twenty two");
			bst.add(28, "twenty eight");
			bst.add(25, "twenty five");
			bst.add(25, "twenty-five");
			bst.add(24, "twenty four");
			bst.add(21, "twenty one");

			KeyValuePair<Integer, String> min = new KeyValuePair<>(8, "eight");
			KeyValuePair<Integer, String> max = new KeyValuePair<>(28, "twenty eight");

			assertEquals(min.getKey(), bst.getMinimumKeyValue().getKey());
			assertEquals(min.getValue(), bst.getMinimumKeyValue().getValue());
			assertEquals(max.getKey(), bst.getMaximumKeyValue().getKey());
			assertEquals(max.getValue(), bst.getMaximumKeyValue().getValue());
		} catch (Exception e) {
			System.err.println();
		}
	}

	@Test
	public void getLeaves() {
		Comparator<Integer> comp = Comparator.naturalOrder();
		BinarySearchTree<Integer, String> bst = new BinarySearchTree<>(comp, 20);

		try {
			bst.add(20, "twenty");
			bst.add(10, "ten");
			bst.add(30, "thirty");
			bst.add(5, "five");
			bst.add(15, "fifteen");
			bst.add(25, "twenty five");
			bst.add(35, "thirty five");

			String leaves = bst.getLeavesValues().toString();
			boolean test = leaves.contains("five") && leaves.contains("fifteen") && leaves.contains("twenty five")
					&& leaves.contains("thirty five");
			assertTrue(test);

		} catch (Exception e) {
			System.err.println();
		}
	}

	@Test
	public void delete() {
		Comparator<Integer> comp = Comparator.naturalOrder();
		BinarySearchTree<Integer, String> bst = new BinarySearchTree<>(comp, 20);

		try {
			bst.add(20, "twenty");
			bst.add(10, "ten");
			bst.add(30, "thirty");
			bst.add(5, "five");
			bst.add(15, "fifteen");
			bst.add(25, "twenty five");
			bst.add(35, "thirty five");

			bst.delete(10);
			bst.delete(20);
			bst.delete(25);

			assertFalse(bst.toString().contains("ten"));
			assertFalse(bst.toString().contains("twenty five"));

		} catch (Exception e) {
			System.err.println();
		}
	}

	@Test
	public void subTrees() {
		Comparator<Integer> comp = Comparator.naturalOrder();
		BinarySearchTree<Integer, String> bst = new BinarySearchTree<>(comp, 20);

		try {
			bst.add(20, "twenty");
			bst.add(10, "ten");
			bst.add(30, "thirty");
			bst.add(5, "five");
			bst.add(15, "fifteen");
			bst.add(25, "twenty five");
			bst.add(35, "thirty five");

			System.out.println(bst);

			bst = bst.subTree(30, 40);

			System.out.println(bst);

		} catch (Exception e) {
			System.err.println();
		}
	}

	@Test
	public void processing() {
		try {
			Comparator<String> comparator = String.CASE_INSENSITIVE_ORDER;
			int maxEntries = 10;
			BinarySearchTree<String, Integer> bst = new BinarySearchTree<String, Integer>(comparator, maxEntries);
			bst.add("Oliver", 1000).add("Arlene", 50000).add("Terry", 60);

			GetDataIntoArrays<String, Integer> callback = new GetDataIntoArrays<String, Integer>();
			bst.processInorder(callback);
			System.out.println("Keys: " + callback.getKeys());
			System.out.println("Values: " + callback.getValues());

		} catch (Exception e) {
			System.err.println();
		}

	}
}

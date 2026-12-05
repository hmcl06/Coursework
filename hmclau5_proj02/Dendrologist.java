package dendrologist;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.Comparator;
import java.util.Scanner;
import java.util.ArrayList;

/**
 * A testbed for an augmented implementation of an AVL tree
 * @author William Duncan, Heath McLaughlin
 * @see AVLTreeAPI
 * <pre>
 * Date: 10-29-2026
 * Course: CSC 3102 
 * Programming Project # 2
 * Instructor: Dr. Duncan 
 * </pre>
 */
public class Dendrologist
{
    public static void main(String[] args) throws FileNotFoundException 
    {
        String usage = "Dendrologist <order-code> <command-file>\n";
        usage += "  <order-code>:\n";
        usage += "  0 ordered by increasing string length, primary key, and reverse lexicographical order, secondary key\n";
        usage += "  -1 for reverse lexicographical order\n";
        usage += "  1 for lexicographical order\n";
        usage += "  -2 ordered by decreasing string\n";
        usage += "  2 ordered by increasing string\n";
        usage += "  -3 ordered by decreasing string length, primary key, and reverse lexicographical order, secondary key\n";
        usage += "  3 ordered by increasing string length, primary key, and lexicographical order, secondary key\n";      
        if (args.length != 2)
        {
            System.out.println(usage);
            throw new IllegalArgumentException("There should be 2 command line arguments.");
        }
        
        //complete the implementation of this method
        int code;
        try {
        	code = Integer.parseInt(args[0]);
        }
        catch (NumberFormatException e) {
        	System.out.println(usage);
        	throw new IllegalArgumentException("Invalid order code: " + args[0]);
        }
        
        Comparator<String> byLength = (x, y) -> Integer.compare(x.length(), y.length());
        Comparator<String> byLengthDesc = (x, y) -> Integer.compare(y.length(), x.length());
        Comparator<String> lexical = (x, y) -> x.compareTo(y);
        Comparator<String> reverseLexical = (x, y) -> y.compareTo(x);
        
        Comparator<String> cmp;
        switch (code) {
        case 0: cmp = (x, y) -> byLength.compare(x, y) != 0 ? byLength.compare(x, y) : reverseLexical.compare(x, y); 
        	break;
        case -1: cmp = reverseLexical;
        	break;
        case 1: cmp = lexical;
        	break;
        case -2: cmp = byLengthDesc;
        	break;
        case 2: cmp = byLength;
        	break;
        case -3: cmp = (x, y) -> byLengthDesc.compare(x, y) != 0 ? byLengthDesc.compare(x, y) : lexical.compare(x, y);
        	break;
        case 3: cmp = (x, y) -> byLength.compare(x, y) != 0 ? byLength.compare(x, y) : lexical.compare(x, y);
        	break;
        default:
        	System.out.println(usage);
        	throw new IllegalArgumentException("Invalid order code: " + code);
        }
       
        AVLTree<String> tree = new AVLTree<>(cmp);
        Scanner input;
        try {
        	input = new Scanner(new FileReader(args[1]));
        }
        catch (FileNotFoundException e) {
        	System.out.println(usage);
        	throw e;
        }
        
        try {
        	while (input.hasNext()) {
        		String command = input.next();
        		switch (command) {
        		case "insert":
        			if (!input.hasNext()) {
        				throw new IllegalArgumentException("File Parsing Error.");
        			}
        			String toInsert = input.next();
        			tree.insert(toInsert);
        			System.out.println("Inserted: " + toInsert);
        			break;
        		case "delete":
        			if (!input.hasNext()) {
        				throw new IllegalArgumentException("File Parsing Error.");
        			}
        			String toDelete = input.next();
        			tree.remove(toDelete);
        			System.out.println("Deleted: " + toDelete);
        			break;
        		case "traverse":
        			System.out.println("In-Order Traversal:");
        			tree.traverse(item -> {System.out.println(item); return null; });
        			break;
        		case "paths":
        			ArrayList<String> paths = tree.genPaths();
        			System.out.println("#Root-to-Leaf Paths:" + paths.size());
        			for (String path : paths) {
        				System.out.println(path);
        			}
        			break;
        		case "stats":
        			System.out.println("Stats: size = " + tree.size() + ", height = " + tree.height() + ", #full-nodes = " + tree.fullCount() + ", fibbonacci? = " + tree.isFibonacci());
        			break;
        		default:
        			throw new IllegalArgumentException("File Parsing Error.");
        	}
        }
    } 
        finally {
        	input.close();
        }
    }
}

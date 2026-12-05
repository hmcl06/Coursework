package graphdemo;

/**
 * A test bed for a weighted digraph abstract data type implementation
 * and implementations of elementary classical graph algorithms that use the
 * ADT
 * @see GraphAPI.java, Graph.java, City.java
 * @author Duncan, Heath McLaughlin
 * <pre>
 * usage: GraphDemo <graphFileName>
 * <graphFileName> - a text file containing the description of the graph
 * in DIMACS file format
 * Date: 11/22/2026
 * course: csc 3102
 * programming project 3
 * Instructor: Dr. Duncan
 * </pre>
 */

import java.io.*;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.Comparator;
import java.util.PriorityQueue; 
import java.util.concurrent.atomic.AtomicBoolean;

public class GraphDemo
{
   public static final Double INFINITY = Double.POSITIVE_INFINITY;
   public static final Integer NIL = -1;

   public static void main(String[] args) throws GraphException
   {
      if (args.length != 1)
      {
         System.out.println("Usage: GraphDemo <filename>");
         System.exit(1);
      }
      City c1, c2;
      Scanner console;
      int menuReturnValue, i,j;
      Function<City,PrintStream> f = aCity -> System.out.printf("%-2d  %-30s%n",aCity.getKey(),aCity.getLabel().trim());      
      Graph<City> g = readGraph(args[0]);      
      long s = g.getOrder();
      menuReturnValue = -1;
      while (menuReturnValue != 0)
      {
         menuReturnValue = menu();
         switch(menuReturnValue)
         {
            case 1: //post-order depth-first-search traversal of g'
               System.out.println();
               System.out.println("Breadth-First-Search Traversal of the Graph In "+args[0]);
               System.out.println("==========================================================================");
               //invoke the bfsTraverse function
               g.bfsTraverse(f);
               // Output should be aligned in two-column format as illustrated below:
               // 1     Charlottetown
               // 4     Halifax
               // 2     Edmonton     

               System.out.println("==========================================================================");
               System.out.println();
               System.out.println("Depth-First-Search Traversal of the Graph In "+args[0]);
               System.out.println("==========================================================================");
               //invoke the dfsTraverse function
               g.dfsTraverse(f);
               // Output should be aligned in two-column format as illustrated below:
               // 1     Charlottetown
               // 4     Halifax
               // 2     Edmonton     

               System.out.println("==========================================================================");
               System.out.println();
               System.out.println();
               break;
            case 2: //Transitive closure (reachability matrix), size, and edge density of the digraph
               System.out.println();
               System.out.println("Transitive Closure of the Digraph in "+args[0]);
               System.out.println("=========================================================================================");
               //Add code here to generate the 0-1 matrix with column widths of 3
               for (i = 1; i <= s; i++) {
            	   for (j = 1; j <= s; j++) {
            		   System.out.printf("%3d", g.isPath(new City(i), new City(j)) ? 1 : 0);
            	   }
            	   System.out.println();
               }
			   
			   //End matrix generation here 
               System.out.println("=========================================================================================");
 			   //Add code to display the size of the graph, and compute and display its edge density:
 			   //Size of the Graph: xxx
               //Edge Density: xxxxx.xx%
               {
            	   long edgeCount = g.countEdges();
            	   double density = (s > 1) ? 100.0 * edgeCount / ((double) s * (s - 1)) : 0.0;
            	   System.out.printf("Size of the Graph: %d%n", s);
            	   System.out.printf("Edge Density: %.2f%%%n", density);
               }
               //End addition of code here
               System.out.println();
               System.out.println();
               break;			   
            case 3: //Connected Components of G                 
                 System.out.println();
                 System.out.println("Connected Components in "+args[0]);
                 System.out.println();      
                 if (g.getOrder() > 0) 
                 {
                     //Add code here to print the list of cities in each component of the graph.
                     //For example:
                     //*** Component # 1 ***
                     //Baton Rouge
                     //Gonzales
                     //Metaire                   
                     //*** Component # 2 ***
                     //Lafayette
                     //Independence
                     //*** Component # 3 ***
                     //Baker
                     //Eunice
                     //Franklin
                     //--------------------------
                     //Number of Components: 3
					 int[] components = new int[(int) g.getOrder()];
					 int numComponents = getComponents(g, components);
					 for (int comp = 1; comp <= numComponents; comp++) {
						 System.out.println("*** Component # " + comp + " ***");
						 for (int v = 1; v <= g.getOrder(); v++) {
							 if (components[v - 1] == comp) {
								 System.out.println(g.retrieveVertex(new City(v)).getLabel().trim());
							 }
						 }
					 }
					 System.out.println("-----------------");
					 System.out.println("Number of Components: " + numComponents);
					 
					 
                     //End code                  
				 }
                 else
                     System.out.println("The graph has no connected component.");
                 System.out.println();
                 System.out.println();
                 System.out.println();
                 break;                            
            case 4: //primMST;
			   int edgesInMST = 0;
               System.out.printf("Enter the root of the MST: ");
               console = new Scanner(System.in);
               j=console.nextInt();                
               int[] mst = new int[(int)g.getOrder()];
               double totalWt = primMST(g,j,mst);
               String cityNameA,cityNameB;
               System.out.println();
               for (i=1; i<=g.getOrder(); i++)
               {
                   if (mst[i-1] < 1)
                       cityNameA = "NONE";
                   else
				   {
					   edgesInMST++;
                       cityNameA = g.retrieveVertex(new City(mst[i-1])).getLabel().trim();
				   }
                   cityNameB = g.retrieveVertex(new City(i)).getLabel().trim();                       
                   System.out.printf("%d-%s parent[%d] <- %d (%s)%n",i,cityNameB,i,mst[i-1],cityNameA);
               }
               System.out.printf("The weight of the minimum spanning tree/forest is %.2f miles.%n",totalWt);    
               System.out.printf("Spanning Tree Edge Density is %.2f%%.%n%n",100.0*edgesInMST/g.countEdges());
			   break;
            default: ;
         } //end switch
      }//end while
   }//end main

   /**
    * This method reads a text file formatted as described in the project description.
    * @param filename the name of the DIMACS formatted graph file.
    * @return an instance of a graph.
    */
   private static Graph<City> readGraph(String filename)
   {
      try
      {
         Graph<City> newGraph = new Graph();
         try (FileReader reader = new FileReader(filename)) 
         {
            char temp;
            City c1, c2, aCity;
            String tmp;
            int k, m, v1, v2, j, size=0, nEdges=0;
            Integer key, v1Key,v2Key;
            Double weight;
            Scanner in = new Scanner(reader);
            while (in.hasNext())
            {
                tmp = in.next();
                temp = tmp.charAt(0);
                if (temp == 'p')
                {
                    size = in.nextInt();
                    nEdges = in.nextInt();
                }
                else if (temp == 'c')
                {
                    in.nextLine();
                }
                else if (temp == 'n')
                {
                    key = in.nextInt();
                    tmp = in.nextLine();
                    aCity = new City(key,tmp);
                    newGraph.insertVertex(aCity); 
                }
                else if (temp == 'e')
                {
                    v1Key = in.nextInt();
                    v2Key = in.nextInt();
                    weight = in.nextDouble();
                    c1 = new City(v1Key);
                    c2 = new City(v2Key);
                    newGraph.insertEdge(c1,c2,weight); 
                }
            }
         }
         return newGraph;
      }
      catch(IOException exception)
      {
            System.out.println("Error processing file: "+exception);
      }
      return null;
   } 

   /**
    * Display the menu interface for the application.
    * @return the menu option selected.
    */  
   private static int menu()
   {
      Scanner console = new Scanner(System.in);
      //int option;
      String option;
      do
      {
         System.out.println("  BASIC WEIGHTED GRAPH APPLICATION   ");
         System.out.println("=======================================================");
         System.out.println("[1] BFS/DFS Traversal of G");
         System.out.println("[2] Transitive Closure of G");
         System.out.println("[3] Connected Components of G");
         System.out.println("[4] Prim's Minimum Spanning Tree/Forest in G");
         System.out.println("[0] Quit");
         System.out.println("=====================================");
         System.out.printf("Select an option: ");         
         option = console.nextLine().trim();
         try
         {
             int choice = Integer.parseInt(option);
             if (choice < 0 || choice > 4)
             {
                System.out.println("Invalid option...Try again");
                System.out.println();
             }
             else
                return choice;
         }
         catch(NumberFormatException e)
         {
            System.out.println("Invalid option...Try again");
         }                           
      }while(true);
   }
  
   /**
    * This method generates a minimum spanning tree rooted at a given
    * vertex, root. If no such MST exists, then it generates a minimum
    * spanning forest.
    * @param g a weighted undirected graph
    * @param root root of the minimum spanning tree, when one exists.
    * @param parent the parent implementation of the minimum spanning tree/forest
    * @return the weight of such a tree or forest.
    * @throws GraphException when this graph is empty
    * <pre>
    * {@code
    * If a minimum spanning tree rooted at r is in the graph,
    * the parent implementation of a minimum spanning tree or forest is
    * determined. If no such tree exist, the parent implementation 
    * of an MSF is generated. If the tree is empty, an exception 
    * is generated.
    * }
    * </pre>
    */ 
   private static double  primMST(Graph<City> g, int root, int[] parent) throws GraphException
   {
      //implement this method
      int i;
      if (g.isEmpty())
          throw new GraphException("Empty graph in call to primMST()");
      if (!g.isVertex(new City(root)))
          throw new GraphException("Non-existent root in call to primMST()");
      int numVertices = (int)g.getOrder();
      double[] dist = new double[numVertices];
      boolean[] processed = new boolean[numVertices];
      for (i=0; i< numVertices; i++) 
      {
          dist[i] = INFINITY;
          parent[i] = -1;
      }
      dist[root - 1] = 0;
      double totalWeight = 0;
      class Node
      {
          public int parent, id;
          public double key;
          public Node()
          {
              
          }
          public Node(int p, int v, double k)
          {
              parent = p;
              id = v;
              key = k;
          }           
      }

      Comparator<Node> cmp = (v1, v2) -> 
      {
          double d = v1.key - v2.key;
          if (d < 0)
              return -1;
          if (d > 0)
              return 1;
          d = v1.id - v2.id;
          if (d < 0)
              return -1;
          if (d > 0)
              return 1;
          return 0;           
      };
      //Define an instance of the PriorityQueue class that uses the comparator;
      //Then implement the priority-queue-based Prim's MST algorithm
      PriorityQueue<Node> pq = new PriorityQueue<>(cmp);
      int start = root;
      int nextStart = 1;
      while (true) {
    	  dist[start - 1] = 0;
    	  pq.add(new Node(NIL, start, 0.0));
    	  while (!pq.isEmpty()) {
    		  Node u = pq.poll();
    		  if (processed[u.id - 1]) {
    			  continue;
    		  }
    		  processed[u.id - 1] = true;
    		  parent[u.id - 1] = u.parent;
    		  totalWeight += u.key;
    		  City cu = new City(u.id);
    		  for (int v = 1; v <= numVertices; v++) {
    			  if (processed[v - 1]) {
    				  continue;
    			  }
    			  City cv = new City(v);
    			  double w;
    			  if (g.isEdge(cu, cv)) {
    				  w = g.retrieveEdge(cu, cv);
    			  } else if (g.isEdge(cv, cu)) {
    				  w = g.retrieveEdge(cv, cu);
    			  } else {
    				  continue;
    			  }
    			  if (w < dist[v - 1]) {
    				  dist[v - 1] = w;
    				  pq.add(new Node(u.id, v, w));
    			  }
    		  }
    	  }
    	  while (nextStart <= numVertices && processed[nextStart - 1]) {
    		  nextStart++;
    	  }
    	  if (nextStart > numVertices) {
    		  break;
    	  }
    	  start = nextStart;
      }
	  
      return totalWeight;                 
   }         
   
   /**
    * Generates the connected components of this graph
    * @param g a graph of city objects
    * @param components an associative array of city
    * key to component number: if components[i] = k, then
    * city i+1 is in component k.
    * @return the number of components in this graph
    * @throws GraphException 
    */
   private static int getComponents(Graph<City> g, int components[]) throws GraphException
   {
      int n = (int) g.getOrder();
      int count = 0;
      for (int i = 0; i < n; i++) {
    	  components[i] = 0;
      }
      for (int start = 1; start <= n; start++) {
    	  if (components[start - 1] != 0) {
    		  continue;
    	  }
    	  count++;
    	  components[start - 1] = count;
    	  Queue<Integer> queue = new LinkedList<>();
    	  queue.add(start);
    	  while (!queue.isEmpty()) {
    		  int u = queue.remove();
    		  City cu = new City(u);
    		  for (int v = 1; v <= n; v++) {
    			  if (components[v - 1] != 0) {
    				  continue;
    			  }
    			  City cv = new City(v);
    			  if (g.isEdge(cu, cv) || g.isEdge(cv, cu)) {
    				  components[v - 1] = count;
    				  queue.add(v);
    			  }
    		  }
    	  }
      }
	  
      return count;
   }
}


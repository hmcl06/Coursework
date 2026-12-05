package singlecorescheduler;
import java.util.*;

/**
 * This class describes a priority min-queue that uses an array-list-based min binary heap 
 * that implements the PQueueAPI interface. The array list holds objects that implement 
 * the parameterized Comparable interface.
 * @author Duncan, Heath McLaughlin
 * <pre>
 * Date: 09-27-2026
 * course: csc 3102
 * Programming Project: 1
 * Instructor: Dr. Duncan
 *
 * DO NOT REMOVE THIS NOTICE (GNU GPL V2):
 * Contact Information: duncanw@lsu.edu
 * Copyright (c) 2026 William E. Duncan
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/> 
 * <pre>
 */
 
 
 /**
  * A min-priority queue implementation that uses an 
  * array list as its data container
  * @param <E> the priority queue element type.   
  */
public class PQueue<E extends Comparable<E>> implements PQueueAPI<E>
{    
   /**
    * A complete tree stored in an array list representing the 
    * binary heap
    */
   private ArrayList<E> tree;
   /**
    * A comparator lambda function that compares two elements of this
    * heap when rebuilding it; cmp.compare(x,y) gives 1. negative when x less than y
    * 2. positive when x greater than y 3. 0 when x equal y
    */   
   private Comparator<? super E> cmp;
   // (x,y) -> x.compareTo(y);
   /**
    * Constructs an empty PQueue using the compareTo method of its data type as the 
	* comparator
    */
   public PQueue()
   {
      //implement this method
	   tree = new ArrayList<>();
	   cmp = (x,y) -> x.compareTo(y);
   }
   
   /**
    * copy constructor
    */
   public PQueue(PQueue<E> pQ)
   {
      //implement this method
	   tree = new ArrayList<>(pQ.tree);
	   cmp = pQ.cmp;
   }
   
   /**
    * A parameterized constructor that uses an externally defined comparator    
    * @param fn - a trichotomous integer value comparator function   
    */
   public PQueue(Comparator<? super E> fn)
   {
      //implement this method
	   tree = new ArrayList<>();
	   cmp = fn;
   }

   public boolean isEmpty()
   {
      //implement this method
      return tree.isEmpty();
   }

   public void add(E obj)
   {
      //implement this method
	   if (obj == null) {
		   throw new IllegalArgumentException("Cannot add null elements.");
	   }
	   tree.add(obj);
	   heapifyUp(tree.size() - 1);
   }

   public E remove() throws PQueueException
   {
      //implement this method
	   if (isEmpty()) {
		   throw new PQueueException("Priority queue underflow: Queue is empty.");
	   }
	   E minElement = tree.get(0);
	   E lastElement = tree.remove(tree.size() - 1);
	   if (!tree.isEmpty()) {
		   tree.set(0, lastElement);
		   heapifyDown(0);
	   }
	  return minElement;
   }
 
   public E peek() throws PQueueException
   {
      //implement this method
	   if (isEmpty()) {
		   throw new PQueueException("Priority queue is empty");
	   }
	  return tree.get(0);
   }

   public int size()
   {
      //implement this method
      return tree.size();
   }
   
   /**
    * Swaps a parent and child elements of this heap at the specified indices
    * @param place an index of the child element on this heap
    * @param parent an index of the parent element on this heap
    */
   private void swap(int place, int parent)
   {
      //implement this method
	   E temp = tree.get(place);
	   tree.set(place, tree.get(parent));
	   tree.set(parent, temp);
   }

    /**
     * Rebuild this priority queue from the 
     * specified index using a trickle up procedure
     * @param index the index at which to begin the rebuild
     */
    private void heapifyUp(int index)
    {
        //implement this method
    	while (index > 0) {
    		int parentIndex = (index - 1)/2;
    		if (cmp.compare(tree.get(index), tree.get(parentIndex)) >= 0) {
    			break;
    		}
    		swap(index, parentIndex);
    		index=parentIndex;
    	}
    }
    
    /**
     * Rebuild this priority queue from the 
     * specified index using a trickle down procedure
     * @param index the index at which to begin the rebuild
     */   
    public void heapifyDown(int index)
    {
        //implement this method
    	int size = tree.size();
    	while (index < size) {
    		int leftChild = 2 * index + 1;
    		int rightChild = 2 * index + 2;
    		int smallest = index;
    		
    		if (leftChild < size && cmp.compare(tree.get(leftChild), tree.get(smallest)) < 0) {
    			smallest = leftChild;
    		}
    		if (rightChild < size && cmp.compare(tree.get(rightChild), tree.get(smallest)) < 0) {
    			smallest = rightChild;
    		}
    		if (smallest == index) {
    			break;
    		}
    		swap(index, smallest);
    		index = smallest;
    	}
    }
}
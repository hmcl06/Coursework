package SearchingAlgorithms;

import Interfaces.Searching;

public class LinearSearch implements Searching{
	public static <T extends Comparable<T>> int search(T[] arr, T elem){
	
		for(int i = 0; i < arr.length; i++){
			if(arr[i].equals(elem)){
				return i;
			}
		}

		return -1;
	}
}

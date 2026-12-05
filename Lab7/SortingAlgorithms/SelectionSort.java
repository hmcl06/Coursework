package SortingAlgorithms;

import Interfaces.Sorting;

public class SelectionSort implements Sorting{
	public static <T extends Comparable<T>> void sort(T[] arr){
		for(int i=0; i< arr.length-1; i++){
			int minIndex = i;

			for(int j=i+1; j<arr.length; j++){
				if(arr[j].compareTo(arr[minIndex]) < 0){
					minIndex =j;
				}
			}

			T smallerNumber = arr[minIndex];
			arr[minIndex] = arr[i];
			arr[i] = smallerNumber;
		}
	}
}

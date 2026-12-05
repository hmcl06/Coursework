package SortingAlgorithms;

import Interfaces.Sorting;

//Student Name: Heath McLaughlin
//LSU ID: 896284248
//Assignment: Lab 7

public class BubbleSort implements Sorting{
	public static <T extends Comparable<T>> void sort(T[] arr){
		for(int i = 0; i < arr.length-1; i++){

			for(int j = 0; j<arr.length-i-1; j++){

				if(arr[j].compareTo(arr[j+1]) > 0){
					T temp = arr[j];
					arr[j] = arr[j+1];
					arr[j+1] = temp;
				}
			}
		}
	}
}

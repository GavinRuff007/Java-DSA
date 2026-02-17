package org.example.search;

public class SearchData {

    public static void insertionSort(char[] data){
        int n = data.length;
        for (int i = 1; i < n; i++) {
            char current = data[i];
            int k = i;
            while(k>0 && data[i -1] > current){
                data[k] = data[k-1];
                k--;
            }
            data[k] = current;
        }

    }

    
}

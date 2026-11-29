package com.ohgiraffers.level02.normal.util.model;

public class ArrayUtil<T> {

    public <T> void swap(T[] arr, int i, int j) {
        T temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public <T> int count(T[] arr, T target) {
        int result = 0;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i].equals(target)) {
                result++;
            }
        }
        return result;
    }

    public <T> T last(T[] arr) {
        return arr[arr.length - 1];
    }

}

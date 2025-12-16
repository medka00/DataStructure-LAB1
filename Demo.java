package com.studyopedia;

public class Demo {
    public static void main(String [] args) {
        MyArrayLinearList list = new MyArrayLinearList();

        list.Push(10);
        list.Push(65);
        list.Push(2);
        list.Push(4);
        list.Push(6);

        int min = list.min();
        System.out.println(min);

        int max = list.max();
        System.out.println(max);

        int sum = list.sum();
        System.out.println(sum);

        float avarage = list.avarage();
        System.out.println(avarage);

        list.removeOdd();
        System.out.println(list);

        list.sort();
        System.out.println(list);
    }
}